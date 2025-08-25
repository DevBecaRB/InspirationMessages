package com.example.inspirationalmessages.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface MessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessages(messages: List<Message>)

    @Query("SELECT * FROM messages ORDER BY RANDOM() LIMIT 1")
    suspend fun getRandomMessage(): Message?

    @Query("SELECT COUNT(*) FROM messages")
    suspend fun getCount(): Int

}
