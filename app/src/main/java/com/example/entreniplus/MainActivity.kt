package com.example.entreniplus

import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.entreniplus.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var enNosotros = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        binding.toolbar.overflowIcon?.setTint(getColor(R.color.md_theme_onPrimary))

        if (savedInstanceState == null) {
            cambiarFragment(InicioFragment(), getString(R.string.titulo_inicio))
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.bottom_home -> {
                    enNosotros = false
                    cambiarFragment(InicioFragment(), getString(R.string.titulo_inicio))
                    true
                }
                R.id.bottom_agregar -> {
                    enNosotros = false
                    cambiarFragment(AgregarFragment(), getString(R.string.titulo_agregar))
                    true
                }
                else -> false
            }
        }


        binding.bottomNavigation.setOnItemReselectedListener { item ->
            if (enNosotros) {
                enNosotros = false
                when (item.itemId) {
                    R.id.bottom_home -> cambiarFragment(InicioFragment(), getString(R.string.titulo_inicio))
                    R.id.bottom_agregar -> cambiarFragment(AgregarFragment(), getString(R.string.titulo_agregar))
                }
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_nosotros_toolbar -> {
                enNosotros = true
                cambiarFragment(NosotrosFragment(), getString(R.string.titulo_nosotros))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun cambiarFragment(fragment: Fragment, titulo: String) {
        binding.toolbar.title = titulo
        supportFragmentManager.beginTransaction()
            .replace(R.id.contenedor_fragments, fragment)
            .commit()
    }

    fun irAInicio() {
        binding.bottomNavigation.selectedItemId = R.id.bottom_home
    }

    fun irAAgregar() {
        binding.bottomNavigation.selectedItemId = R.id.bottom_agregar
    }
}