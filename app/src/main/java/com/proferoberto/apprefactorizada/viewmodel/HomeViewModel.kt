package com.proferoberto.apprefactorizada.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.proferoberto.apprefactorizada.repository.ProductoRepository
import androidx.compose.runtime.State
import androidx.lifecycle.viewModelScope
import com.proferoberto.apprefactorizada.model.Producto
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/*
    Gestiona estado + lógica de UI.
    Usa MutableState, StateFlow, o LiveData.
    Nada de UI ni contexto aquí.
*/

//class HomeViewModel : ViewModel() {
//
//    private val repository = ProductoRepository()
//
//    private val _productos = mutableStateOf(emptyList<Producto>())
//    val productos: State<List<Producto>> = _productos
//
//    init {
//        _productos.value = repository.getProductos()
//    }
//}

class HomeViewModel(
    private val repository: ProductoRepository
) : ViewModel() {

    val productos = repository.productos.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun agregarProducto(nombre: String, precio: Int, descripcion: String) {
        viewModelScope.launch {
            repository.insertar(
                Producto(
                    nombre = nombre,
                    precio = precio,
                    descripcion = descripcion
                )
            )
        }
    }

    fun eliminarProducto(producto: Producto) {
        viewModelScope.launch {
            repository.eliminar(producto)
        }
    }
}
