
package com.dagonjohnwinloyds.studentrecords.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [Student::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun studentDao(): StudentDao

    companion object {

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "student_records.db"
                )
                    .addCallback(object : RoomDatabase.Callback() {

                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)

                            db.execSQL(
                                "INSERT INTO students (name, course, yearLevel) " +
                                        "VALUES ('ALVAREZ, KIAN CLARK P.', 'BSIT', 3)"
                            )

                            db.execSQL(
                                "INSERT INTO students (name, course, yearLevel) " +
                                        "VALUES ('APARICE, JOSE PAUL L.', 'BSIT', 3)"
                            )

                            db.execSQL(
                                "INSERT INTO students (name, course, yearLevel) " +
                                        "VALUES ('BUNAO, RON RUPERT M.', 'BSIT', 3)"
                            )

                            db.execSQL(
                                "INSERT INTO students (name, course, yearLevel) " +
                                        "VALUES ('DAGON, JOHN WINLOYD S.', 'BSIT', 3)"
                            )

                            db.execSQL(
                                "INSERT INTO students (name, course, yearLevel) " +
                                        "VALUES ('DALDE, LEANNE JANELLE B.', 'BSIT', 3)"
                            )
                        }
                    })
                    .build().also {
                        INSTANCE = it
                    }
            }
    }
}
