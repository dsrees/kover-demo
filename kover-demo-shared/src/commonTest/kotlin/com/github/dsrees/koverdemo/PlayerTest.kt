package com.github.dsrees.koverdemo

import comgithubdsreeskoverdemo.Player
import kotlinx.coroutines.test.runTest
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class PlayerTest : KoinTest {
    private val dao: PlayerDao by inject()

    @BeforeTest
    fun setup() {
        startKoinTest()
    }

    @AfterTest
    fun teardown() = stopKoin()

    @Test
    fun `inserts a single player`() =
        runTest {
            val player = Player(id = "1", name = "John Doe", color = "#FF0000")
            dao.insertPlayer(player)

            val result = dao.getPlayer("1")
            assertEquals("John Doe", result?.name)
            assertEquals("#FF0000", result?.color)
        }

    @Test
    fun `deletes a player`() =
        runTest {
            val player = Player(id = "1", name = "John Doe", color = "#FF0000")
            dao.insertPlayer(player)

            dao.deletePlayer("1")

            val result = dao.getPlayer("1")
            assertNull(result)
        }
}
