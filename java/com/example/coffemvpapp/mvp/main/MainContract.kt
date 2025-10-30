package com.example.coffemvpapp.mvp.main
 
interface MainContract { 
    interface View { 
        fun mostrarCafesEnSpinner(nombres: List<String>) 
        fun navegarADetalle(cafeId: Int) 
    } 
 
    interface Presenter { 
        fun cargarCafes() 
        fun onCafeSeleccionado(posicion: Int) 
        fun onBotonVerDetallesClicked() 
        fun attachView(view: View) 
        fun detachView() 
    } 
} 
