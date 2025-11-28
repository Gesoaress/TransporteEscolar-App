# 🚌 Transporte Escolar – Aplicativo Mobile em Kotlin (Android)

Aplicativo desenvolvido para facilitar a **gestão do transporte escolar**, trazendo uma interface simples e organizada para consulta de alunos, responsáveis, escolas, condutores, rotas, turmas e embarque.

O app foi construído ao longo do semestre como parte da disciplina de **Desenvolvimento Mobile**, com foco em navegação, fragmentos, XML e boas práticas no Android.

---

## 📱 🎥 Demonstração do App (Resumo)

O sistema utiliza um **menu lateral (Drawer)** que permite navegar entre todas as telas:

- Alunos  
- Responsáveis  
- Escolas  
- Condutores  
- Turmas  
- Rotas  
- Embarque  
- Integrantes  
- Logout  

Cada item do menu carrega um **fragmento** correspondente dentro da MainActivity.

---

# 🧭 1. Objetivo do Aplicativo

O app tem como objetivo oferecer uma interface simples para gerenciar informações do transporte escolar, criando a base estrutural para futura integração com bancos de dados e APIs.

### 🎯 O aplicativo resolve:
- Falta de organização de dados do transporte escolar  
- Dificuldade em consultar informações rapidamente  
- Navegação confusa em apps sem uma arquitetura modular  

### 👥 Público-alvo:
- Escolas  
- Motoristas do transporte escolar  
- Empresas pequenas do setor  
- Responsáveis por estudantes  

---

# 🏗 2. Arquitetura e Estrutura do Projeto

O projeto segue a arquitetura **Activity + Fragments**, dividindo cada tela em um fragmento independente.

### ✔ Tecnologias e bibliotecas utilizadas:
- **Kotlin**  
- **AndroidX**  
- **Fragments**  
- **ViewBinding**  
- **DrawerLayout + NavigationView**  
- **ConstraintLayout / LinearLayout**  
- **Material Design Components**

### ✔ Organização interna:
```
/ui
   /home
       AlunosFragment
       ResponsaveisFragment
       TurmasFragment
       EscolasFragment
       CondutoresFragment
       RotasFragment
       EmbarqueFragment
       IntegrantesFragment
   /login
       LoginActivity

MainActivity.kt
activity_main.xml
nav_menu.xml
fragment_[nome].xml
```

---

# 🧩 3. Estrutura das Telas (XML)

Cada fragmento possui um layout próprio:

- Criado em XML  
- Usando **ConstraintLayout** ou **LinearLayout**  
- Componentes principais:
  - `TextView`
  - `Button`
  - `ImageView`
  - `ToolBar`
  - `DrawerLayout`
  - `NavigationView`

O arquivo `activity_main.xml` contém:

- Toolbar  
- DrawerLayout  
- NavigationView  
- Container para fragments (`fragmentContainer`)  

---

# 🧭 4. Navegação do Aplicativo

A navegação ocorre exclusivamente via:

- `Navigation Drawer`  
- `FragmentManager`  
- `FragmentTransaction.replace()`  

Exemplo de troca de tela (MainActivity):
```kotlin
supportFragmentManager.beginTransaction()
    .replace(R.id.fragmentContainer, AlunosFragment())
    .commit()
```

---

# 🗂 5. Banco de Dados / API

### ❌ Banco de dados atual:
O projeto **não utiliza banco de dados no momento**.

### ✔ Planejamento para próximas versões:
- **Room (SQLite local)**  
- **Firebase Realtime Database ou Firestore**  
- **API com Retrofit + Node.js + MySQL**

---

# 📝 6. Funcionalidades Implementadas

| Funcionalidade | Status |
|----------------|--------|
| Menu lateral (Drawer) integrado à Toolbar | ✔ |
| Navegação entre fragmentos | ✔ |
| Telas de gestão (Alunos, Turmas, Rotas, etc.) | ✔ |
| Logout | ✔ |
| Estrutura preparada para CRUD | ✔ |
| Banco de dados | ❌ |
| API | ❌ |
| Autenticação real | ❌ |

---

# 🔄 7. Fluxo Principal

1. Usuário abre o app  
2. MainActivity carrega o fragmento inicial (Alunos)  
3. Menu lateral permite navegar para outras áreas  
4. Logout redireciona para LoginActivity  

---

# 🚀 8. Possíveis Melhorias

Próximas versões podem incluir:

- Integração com banco de dados (Room)  
- API externa com Retrofit  
- CRUD completo para alunos, responsáveis, etc.  
- Adição de RecyclerViews para listas  
- MVVM + LiveData + ViewModel  
- Melhorias visuais (Material Design 3)  
- Tema dark  
- Sistema de autenticação com Firebase  

---

# 📦 9. Como Rodar o Projeto

### ✔ Pré-requisitos
- Android Studio instalado  
- SDK do Android configurado  
- Java 11 / JDK 11  
- Emulador ou celular Android

### ✔ Passo a passo
```bash
git clone https://github.com/SeuUsuario/SeuRepositorio.git
abrir o gráfico no Android Studio
sincronizar o Gradle
rodar no emulador ou dispositivo físico
```

---

# 👩‍💻 10. Desenvolvedores

- **Geovane Soares da Silva**

---

# 📎 11. Licença

Este projeto é de uso acadêmico.

---
