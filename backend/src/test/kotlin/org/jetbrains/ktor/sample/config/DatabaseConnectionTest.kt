package org.jetbrains.ktor.sample.config

import kotlin.test.Test
import kotlin.test.assertTrue
import org.jetbrains.ktor.sample.PostgresContainer

class DatabaseConnectionTest {
    @Test
    fun connectsToLocalPostgresWithoutSsl() {
        dataSource(PostgresContainer.getDatabaseConfig()).use { source ->
            source.connection.use { connection -> assertTrue(connection.isValid(5)) }
        }
    }
}
