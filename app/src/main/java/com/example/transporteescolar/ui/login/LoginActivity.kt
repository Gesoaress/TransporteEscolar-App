package com.example.transporteescolar.ui.login

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.transporteescolar.MainActivity
import com.example.transporteescolar.data.DatabaseHelper
import com.example.transporteescolar.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        db = DatabaseHelper(this)

        // 🔹 Ação do botão de login
        binding.btnLogin.setOnClickListener {
            val usuario = binding.edtUsuario.text.toString()
            val senha = binding.edtSenha.text.toString()

            if (usuario.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
            } else {
                val usuarios = db.getAll("usuarios")
                val user = usuarios.find { it["email"] == usuario && it["senha"] == senha }

                if (user != null) {
                    Toast.makeText(this, "Bem-vindo, ${user["nome"]}!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this, "Usuário ou senha incorretos!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 🔹 Ação do texto "Criar conta"
        binding.txtCriarConta.setOnClickListener {
            val intent = Intent(this, CadastroActivity::class.java)
            startActivity(intent)
        }
    }
}
