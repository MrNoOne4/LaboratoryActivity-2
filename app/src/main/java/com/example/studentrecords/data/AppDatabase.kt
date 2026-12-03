package com.example.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                ).addCallback(object : RoomDatabase.Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        // Insert 5 sample students on database creation
                        CoroutineScope(Dispatchers.IO).launch {
                            val dao = getInstance(context).studentDao()
                            dao.insert(Student(name = "Juan Dela Cruz", course = "BSIT", yearLevel = 3))
                            dao.insert(Student(name = "Maria Santos", course = "BSCS", yearLevel = 2))
                            dao.insert(Student(name = "Pedro Penduko", course = "BSIS", yearLevel = 4))
                            dao.insert(Student(name = "Ana Reyes", course = "BSIT", yearLevel = 1))
                            dao.insert(Student(name = "Clara Gomez", course = "BSEMC", yearLevel = 3))
                        }
                    }
                }).build().also { INSTANCE = it }
            }
    }
}