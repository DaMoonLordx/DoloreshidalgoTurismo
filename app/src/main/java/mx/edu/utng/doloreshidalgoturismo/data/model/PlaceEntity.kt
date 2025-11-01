package mx.edu.utng.doloreshidalgoturismo.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa un lugar turístico en la base de datos [cite: 2320]
 * Es como una ficha de registro con toda la información importante [cite: 2321]
 */
@Entity(tableName = "places") // Este es el nombre de nuestra "tabla" en la base de datos
data class PlaceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val name: String,               // Ejemplo: "Parroquia de Nuestra Señora" [cite: 2327]
    val description: String,        // Descripción del lugar [cite: 2328]
    val latitude: Double,           // Coordenada latitud [cite: 2329]
    val longitude: Double,          // Coordenada longitud [cite: 2330]
    val category: String,           // Ejemplo: "Iglesia", "Museo", "Restaurante" [cite: 2331]
    val markerColor: String,        // Color del marcador en formato HEX (#FF0000) [cite: 2332]
    val isFavorite: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)