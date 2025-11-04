package com.pmob.baseproj5

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface UsersDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(users: Users)

    @Update
    fun update(users: Users)

    @Delete
    fun delete(users: Users)

    @Query("SELECT * from users ORDER BY id ASC")
    fun getAllUsers(): LiveData<List<Users>>

    @Query("SELECT * FROM users WHERE id = :usersId")
    fun getUsersById(usersId: Int): Users
}