package com.example.coffemvpapp.mvp.main
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import com.example.coffemvpapp.R
import com.example.coffemvpapp.mvp.detail.DetailActivity

class MainActivity : AppCompatActivity(), MainContract.View {

    private lateinit var spinnerCafe: Spinner
    private lateinit var btnVerDetalles: Button
    private lateinit var presenter: MainPresenter  // lateinit var

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupPresenter()
        setupSpinnerListener()
        setupButtonListener()

        // Cargar cafés al final
        presenter.cargarCafes()
    }

    private fun initViews() {
        spinnerCafe = findViewById(R.id.spinnerCafe)        // ID correcto
        btnVerDetalles = findViewById(R.id.btnVerDetalles)  // ID correcto
    }

    private fun setupPresenter() {
        presenter = MainPresenter()
        presenter.attachView(this)
    }

    private fun setupSpinnerListener() {
        spinnerCafe.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                presenter.onCafeSeleccionado(position)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
    }

    private fun setupButtonListener() {
        btnVerDetalles.setOnClickListener {
            presenter.onBotonVerDetallesClicked()
        }
    }

    override fun mostrarCafesEnSpinner(nombres: List<String>) {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, nombres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCafe.adapter = adapter
    }

    override fun navegarADetalle(cafeId: Int) {
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("CAFE_ID", cafeId)
        startActivity(intent)
    }

    override fun onDestroy() {
        presenter.detachView()
        super.onDestroy()
    }
}
