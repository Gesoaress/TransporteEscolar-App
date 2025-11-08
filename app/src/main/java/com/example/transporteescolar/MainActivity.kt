package com.example.transporteescolar

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import com.example.transporteescolar.databinding.ActivityMainBinding
import com.example.transporteescolar.ui.home.AlunosFragment
import com.google.android.material.navigation.NavigationView
import com.example.transporteescolar.ui.login.LoginActivity
import com.example.transporteescolar.ui.home.ResponsaveisFragment
import com.example.transporteescolar.ui.home.TurmasFragment
import com.example.transporteescolar.ui.home.EscolasFragment
import com.example.transporteescolar.ui.home.CondutoresFragment
import com.example.transporteescolar.ui.home.EmbarqueFragment
import com.example.transporteescolar.ui.home.RotasFragment
import com.example.transporteescolar.ui.home.IntegrantesFragment





class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var toggle: ActionBarDrawerToggle

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        toggle = ActionBarDrawerToggle(
            this,
            binding.drawerLayout,
            binding.toolbar,
            R.string.navigation_drawer_open,
            R.string.navigation_drawer_close
        )

        binding.drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        binding.navigationView.setNavigationItemSelectedListener(this)

        // Fragment padrão
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, AlunosFragment())
            .commit()
    }

    override fun onNavigationItemSelected(item: android.view.MenuItem): Boolean {
        when (item.itemId) {

            R.id.nav_alunos -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, AlunosFragment()).commit()

            R.id.nav_responsaveis -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, ResponsaveisFragment()).commit()

            R.id.nav_turmas -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, TurmasFragment()).commit()

            R.id.nav_escolas -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, EscolasFragment()).commit()

            R.id.nav_condutores -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, CondutoresFragment()).commit()

            // 🚐 Aqui está a correção — adicionando o fragmento de Rotas
            R.id.nav_rotas -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, com.example.transporteescolar.ui.home.RotasFragment())
                .commit()

            R.id.nav_embarque -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, com.example.transporteescolar.ui.home.EmbarqueFragment())
                .commit()

            R.id.nav_integrantes -> supportFragmentManager.beginTransaction()
                .replace(R.id.fragmentContainer, IntegrantesFragment())
                .commit()





            R.id.nav_logout -> {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }

        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }



    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}
