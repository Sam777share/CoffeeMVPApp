package com.example.coffemvpapp.mvp.detail
 
import android.os.Bundle 
import android.text.Editable 
import android.text.TextWatcher 
import android.view.View 
import android.widget.EditText 
import android.widget.TextView 
import androidx.appcompat.app.AppCompatActivity 
import com.example.coffemvpapp.R
import com.example.coffemvpapp.model.VariedadCafe
 
class DetailActivity : AppCompatActivity(), DetailContract.View { 
 
    private lateinit var tvNombre: TextView 
    private lateinit var tvDescripcion: TextView 
    private lateinit var tvPrecio: TextView 
    private lateinit var tvStock: TextView 
    private lateinit var etCantidad: EditText 
    private lateinit var tvTotal: TextView 
    private lateinit var tvError: TextView 
 
    private val presenter = DetailPresenter() 
 
    override fun onCreate(savedInstanceState: Bundle?) { 
        super.onCreate(savedInstanceState) 
        setContentView(R.layout.activity_detail) 
 
        initViews() 
        presenter.attachView(this) 
 
        val cafeId = intent.getIntExtra("CAFE_ID", 1) 
        presenter.cargarCafe(cafeId) 
 
        etCantidad.addTextChangedListener(object : TextWatcher { 
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {} 
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {} 
            override fun afterTextChanged(s: Editable?) { 
                presenter.onCantidadCambiada(s.toString()) 
            } 
        }) 
    } 
 
    private fun initViews() { 
        tvNombre = findViewById(R.id.tvNombre) 
        tvDescripcion = findViewById(R.id.tvDescripcion) 
        tvPrecio = findViewById(R.id.tvPrecio) 
        tvStock = findViewById(R.id.tvStock) 
        etCantidad = findViewById(R.id.etCantidad) 
        tvTotal = findViewById(R.id.tvTotal) 
        tvError = findViewById(R.id.tvError) 
        tvError.visibility = View.GONE 
    } 
 
    override fun mostrarDetalles(cafe: VariedadCafe) { 
        tvNombre.text = cafe.nombre 
        tvDescripcion.text = cafe.descripcion 
        tvPrecio.text = "Precio: $${cafe.precio}" 
        tvStock.text = "Stock: ${cafe.stock}" 
    } 
 
    override fun mostrarTotal(total: String) { 
        tvTotal.text = "Total a Pagar: $total" 
        tvTotal.setTextColor(resources.getColor(android.R.color.holo_green_dark, theme)) 
    } 
 
    override fun mostrarError(mensaje: String) { 
        tvError.visibility = View.VISIBLE 
        tvError.text = mensaje 
        tvTotal.setTextColor(resources.getColor(android.R.color.holo_red_dark, theme)) 
    } 
 
    override fun ocultarError() { 
        tvError.visibility = View.GONE 
    } 
 
    override fun onDestroy() { 
        presenter.detachView() 
        super.onDestroy() 
    } 
} 
