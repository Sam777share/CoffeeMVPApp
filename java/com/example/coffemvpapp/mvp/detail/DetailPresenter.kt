package com.example.coffemvpapp.mvp.detail
 
import com.example.coffemvpapp.model.CafeRepository
import java.text.NumberFormat 
import java.util.* 
 
class DetailPresenter : DetailContract.Presenter { 
    private var view: DetailContract.View? = null 
    private val repository = CafeRepository() 
    private lateinit var cafe: com.example.coffemvpapp.model.VariedadCafe
 
    override fun cargarCafe(cafeId: Int) { 
        cafe = repository.obtenerVariedadesDeCafe().find { it.id == cafeId }!! 
        view?.mostrarDetalles(cafe) 
        view?.ocultarError() 
        view?.mostrarTotal("$0.00") 
    } 
 
    override fun onCantidadCambiada(cantidadTexto: String) { 
        if (cantidadTexto.isEmpty()) { 
            view?.mostrarTotal("$0.00") 
            view?.ocultarError() 
            return 
        } 
 
        val cantidad = cantidadTexto.toIntOrNull() ?: 0 
        if (cantidad <= 0) { 
            view?.mostrarTotal("$0.00") 
            view?.ocultarError() 
            return 
        } 
 
        if (cantidad <= cafe.stock) {
            view?.mostrarError("Stock insuficiente. Máximo: ${cafe.stock}") 
            view?.mostrarTotal("$0.00") 
        } else { 
            view?.ocultarError() 
            val total = cafe.precio * cantidad 
            val formato = NumberFormat.getCurrencyInstance(Locale("es", "CO")) 
            view?.mostrarTotal(formato.format(total)) 
        } 
    } 
 
    override fun attachView(view: DetailContract.View) { 
        this.view = view 
    } 
 
    override fun detachView() { 
        this.view = null 
    } 
} 
