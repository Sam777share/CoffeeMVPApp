package com.example.coffemvpapp.mvp.main
 
import com.example.coffemvpapp.model.CafeRepository
 
class MainPresenter : MainContract.Presenter { 
    private var view: MainContract.View? = null 
    private val repository = CafeRepository() 
    private val cafes = mutableListOf<com.example.coffemvpapp.model.VariedadCafe>()
    private var posicionSeleccionada = 0 
 
    override fun cargarCafes() { 
        cafes.clear() 
        cafes.addAll(repository.obtenerVariedadesDeCafe()) 
        val nombres = cafes.map { it.nombre } 
        view?.mostrarCafesEnSpinner(nombres) 
    } 
 
    override fun onCafeSeleccionado(posicion: Int) { 
        posicionSeleccionada = posicion 
    } 
 
    override fun onBotonVerDetallesClicked() { 
        if (posicionSeleccionada in cafes.indices) { 
            view?.navegarADetalle(cafes[posicionSeleccionada].id) 
        } 
    } 
 
    override fun attachView(view: MainContract.View) { 
        this.view = view 
    } 
 
    override fun detachView() { 
        this.view = null 
    } 
} 
