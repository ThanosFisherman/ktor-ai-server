package org.jetbrains.ktor.sample.config

import kotlin.test.Test
import kotlin.test.assertEquals

class DatabaseConfigTest {
    private val config =
        DatabaseConfig(
            driverClassName = "org.postgresql.Driver",
            host = "localhost",
            port = 5432,
            name = "test",
            username = "user",
            password = "password",
            maxPoolSize = 2,
            cachePrepStmts = true,
            prepStmtCacheSize = 250,
            prepStmtCacheSqlLimit = 2048,
        )

    @Test
    fun defaultsToPreferSsl() {
        assertEquals("prefer", hikariConfig(config).dataSourceProperties.getProperty("sslmode"))
    }

    @Test
    fun honorsConfiguredSslMode() {
        assertEquals(
            "verify-full",
            hikariConfig(config.copy(sslMode = "verify-full"))
                .dataSourceProperties
                .getProperty("sslmode"),
        )
    }
}
