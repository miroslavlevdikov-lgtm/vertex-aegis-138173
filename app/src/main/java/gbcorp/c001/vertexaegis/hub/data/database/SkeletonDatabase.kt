package gbcorp.c001.vertexaegis.hub.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import gbcorp.c001.vertexaegis.hub.data.dao.CartItemDao
import gbcorp.c001.vertexaegis.hub.data.dao.OrderDao
import gbcorp.c001.vertexaegis.hub.data.database.converter.Converters
import gbcorp.c001.vertexaegis.hub.data.entity.CartItemEntity
import gbcorp.c001.vertexaegis.hub.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class VRTXGDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}