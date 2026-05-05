package dex.alpha.hostelyangu.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface BookingDetailsDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookingDetails(bookingDetails: BookingDetails)

    @Query("SELECT * FROM BookingDetails WHERE registrationNumber = :registrationNumber")
    suspend fun getBookingDetails(registrationNumber: String): BookingDetails?

    @Query("SELECT * FROM BookingDetails")
    suspend fun getAllBookingDetails(): List<BookingDetails>

    @Query("SELECT * FROM BookingDetails")
    fun getAllBookingDetailsFlow(): Flow<List<BookingDetails>>

    @Query("DELETE FROM BookingDetails")
    suspend fun deleteAllBookingDetails()

    @Query("SELECT nameOfStudent FROM BookingDetails LIMIT 1")
    suspend fun getStudentName(): String?
}
