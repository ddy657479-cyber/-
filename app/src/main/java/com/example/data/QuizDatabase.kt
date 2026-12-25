package com.example.data

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "stage_progress")
data class StageProgressEntity(
    @PrimaryKey val stageKey: String, // e.g., "easy_1"
    val difficultyKey: String,
    val stageNumber: Int,
    val stars: Int = 0,
    val bestScore: Int = 0,
    val bestCorrect: Int = 0,
    val timesPlayed: Int = 0
)

@Entity(tableName = "player_profile")
data class PlayerProfileEntity(
    @PrimaryKey val id: Int = 1,
    val totalXp: Int = 0,
    val totalAnswered: Int = 0,
    val totalCorrect: Int = 0,
    val bestStreak: Int = 0,
    val currentStreak: Int = 0,
    val quickMixPlayed: Int = 0,
    val soundEnabled: Boolean = true,
    val hapticsEnabled: Boolean = true
)

@Dao
interface QuizDao {
    @Query("SELECT * FROM stage_progress")
    fun observeAllStages(): Flow<List<StageProgressEntity>>

    @Query("SELECT * FROM stage_progress WHERE stageKey = :stageKey LIMIT 1")
    suspend fun getStage(stageKey: String): StageProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertStage(entity: StageProgressEntity)

    @Query("DELETE FROM stage_progress")
    suspend fun clearStages()

    @Query("SELECT * FROM player_profile WHERE id = 1 LIMIT 1")
    fun observeProfile(): Flow<PlayerProfileEntity?>

    @Query("SELECT * FROM player_profile WHERE id = 1 LIMIT 1")
    suspend fun getProfile(): PlayerProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(entity: PlayerProfileEntity)

    @Query("DELETE FROM player_profile")
    suspend fun clearProfile()
}

@Database(
    entities = [StageProgressEntity::class, PlayerProfileEntity::class],
    version = 1,
    exportSchema = false
)
abstract class QuizDatabase : RoomDatabase() {
    abstract fun quizDao(): QuizDao

    companion object {
        @Volatile
        private var INSTANCE: QuizDatabase? = null

        fun getInstance(context: Context): QuizDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    QuizDatabase::class.java,
                    "taj_al_marifa.db"
                ).fallbackToDestructiveMigration(dropAllTables = true).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
