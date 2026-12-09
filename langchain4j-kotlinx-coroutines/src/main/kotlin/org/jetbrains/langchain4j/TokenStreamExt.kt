package org.jetbrains.langchain4j

import dev.langchain4j.service.TokenStream
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.channels.trySendBlocking
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.channelFlow
import me.kpavlov.langchain4j.kotlin.model.chat.StreamingChatModelReply

fun TokenStream.asFlow(): Flow<String> = channelFlow {
    onPartialResponse { trySendBlocking(it) }
    onCompleteResponse { close() }
    onError { close(it) }
    start()
    awaitClose()
}

fun TokenStream.asReplyFlow(): Flow<StreamingChatModelReply> =
    channelFlow<StreamingChatModelReply> {
        onPartialResponse { token ->
            trySendBlocking(StreamingChatModelReply.PartialResponse(token))
        }
        onCompleteResponse { response ->
            trySendBlocking(StreamingChatModelReply.CompleteResponse(response))
            close()
        }
        onError { throwable ->
            close(throwable)
        }
        start()
        awaitClose()
    }
