package com.github.dsrees.koverdemo

import app.cash.sqldelight.db.SqlDriver

/**
 * When running tests, we want to test with a real database that exists
 * only in memory. Creating in-memory driver is unique to each test target.
 */
internal expect fun testSqlDriver(): SqlDriver
