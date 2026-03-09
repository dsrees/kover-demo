package com.github.dsrees.koverdemo

import app.cash.sqldelight.async.coroutines.awaitAsOneOrNull
import comgithubdsreeskoverdemo.Player

class PlayerDao(
    private val db: KoverDemoDatabase,
) {
    suspend fun insertPlayer(player: Player): Long =
        db.playerQueries
            .insertPlayer(player)

    suspend fun getPlayer(playerId: String): Player? =
        db.playerQueries
            .getPlayer(playerId)
            .awaitAsOneOrNull()

    suspend fun deletePlayer(playerId: String): Long =
        db.playerQueries
            .deletePlayer(playerId)
}
