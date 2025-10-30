package com.example.coffemvpapp.mvp.detail
 
import com.example.coffemvpapp.model.VariedadCafe
 
interface DetailContract { 
    interface View {
        fun mostrarDetalles(cafe: VariedadCafe)
        fun mostrarTotal(total: String)
        fun mostrarError(mensaje: String)
        fun ocultarError()
    }
    interface Presenter { 
        fun cargarCafe(cafeId: Int) 
        fun onCantidadCambiada(cantidadTexto: String) 
        fun attachView(view: View) 
        fun detachView() 
    } 
} 
