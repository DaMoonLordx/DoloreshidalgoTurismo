package mx.edu.utng.doloreshidalgoturismo.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import mx.edu.utng.doloreshidalgoturismo.data.dao.PlaceDao
import mx.edu.utng.doloreshidalgoturismo.data.model.PlaceEntity

/**
 * Base de datos principal de la aplicación
 * Singleton: solo existe una instancia en toda la app (como un único archivo maestro)
 */
@Database(
    entities = [PlaceEntity::class], // Las "fichas" que usará
    version = 1,                     // La versión de nuestra base de datos
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // Le dice a la BD que conozca al "bibliotecario" (DAO)
    abstract fun placeDao(): PlaceDao

    companion object {
        // @Volatile asegura que todos los hilos vean la misma instancia
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Obtener o crear la base de datos
         * Patrón Singleton: garantiza una única instancia
         */
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "dolores_hidalgo_tourism_db" // Nombre del archivo de la BD
                )
                    .fallbackToDestructiveMigration()  // Si cambias la estructura, borra y recrea (solo para desarrollo)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}