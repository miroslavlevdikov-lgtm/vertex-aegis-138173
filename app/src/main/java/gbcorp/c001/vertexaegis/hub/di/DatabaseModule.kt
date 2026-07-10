package gbcorp.c001.vertexaegis.hub.di

import androidx.room.Room
import gbcorp.c001.vertexaegis.hub.data.database.VRTXGDatabase
import org.koin.dsl.module

private const val DB_NAME = "vrtxgdb"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = VRTXGDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<VRTXGDatabase>().cartItemDao() }

    single { get<VRTXGDatabase>().orderDao() }
}