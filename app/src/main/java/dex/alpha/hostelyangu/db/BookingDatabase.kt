package dex.alpha.hostelyangu.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [BookingDetails::class], version = 1)
abstract class BookingDatabase : RoomDatabase() {
    abstract fun bookingDetailsDao(): BookingDetailsDao
}
