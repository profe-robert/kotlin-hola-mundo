package com.proferoberto.apprefactorizada.repository

//import com.proferoberto.apprefactorizada.R
//import com.proferoberto.apprefactorizada.model.Producto
//
//class ProductoRepository {
//    // GET
//    fun getProductos() = listOf(
//        Producto(1, "Fender Stratocaster", 350000, R.drawable.image),
//        Producto(2, "Amplificador Marshall", 420000, R.drawable.image),
//        Producto(3, "Pedal de bateria", 50000, R.drawable.image)
//
//    )
//}

import com.proferoberto.apprefactorizada.data.database.ProductoDao
import com.proferoberto.apprefactorizada.model.Producto
import kotlinx.coroutines.flow.Flow

class ProductoRepository(
    private val dao: ProductoDao
) {

    val productos: Flow<List<Producto>> = dao.getAll()

    suspend fun insertar(producto: Producto) {
        dao.insert(producto)
    }

    suspend fun eliminar(producto: Producto) {
        dao.delete(producto)
    }

    suspend fun obtenerPorId(id: Int): Producto? {
        return dao.getById(id)
    }
}
