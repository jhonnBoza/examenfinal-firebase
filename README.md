# ProductManager

Aplicación móvil Android desarrollada con Kotlin, Jetpack Compose, Firebase (Authentication + Firestore) y arquitectura MVVM.

## 📋 Descripción

ProductManager es una aplicación que permite a los usuarios gestionar sus productos de manera eficiente. Los usuarios pueden registrarse, iniciar sesión, y realizar operaciones CRUD completas sobre sus productos.

## ✨ Funcionalidades

### Autenticación
- ✅ Registro de usuarios con email y contraseña
- ✅ Inicio de sesión
- ✅ Validación de campos
- ✅ Manejo de errores de Firebase

### Gestión de Productos
- ✅ Crear productos (nombre, precio, stock, categoría)
- ✅ Ver lista de productos en tiempo real
- ✅ Editar productos existentes
- ✅ Eliminar productos
- ✅ Filtrado por usuario (cada usuario ve solo sus productos)

## 🏗️ Arquitectura

El proyecto sigue la arquitectura **MVVM** (Model-View-ViewModel):

- **Model**: `Product.kt` - Modelo de datos
- **View**: Pantallas Compose (`LoginScreen`, `RegisterScreen`, `ProductListScreen`, `ProductFormScreen`)
- **ViewModel**: `AuthViewModel`, `ProductViewModel` - Lógica de negocio y estado
- **Repository**: `AuthRepository`, `ProductRepository` - Acceso a datos (Firebase)

## 🛠️ Tecnologías Utilizadas

- **Kotlin**: Lenguaje de programación
- **Jetpack Compose**: Framework de UI declarativa
- **Firebase Authentication**: Autenticación de usuarios
- **Cloud Firestore**: Base de datos NoSQL en tiempo real
- **Navigation Compose**: Navegación entre pantallas
- **ViewModel**: Gestión de estado y ciclo de vida
- **Coroutines & Flow**: Programación asíncrona y streams reactivos

## 📁 Estructura del Proyecto

```
app/src/main/java/edu/pe/tecsup/productmanager/
├── data/
│   ├── model/
│   │   └── Product.kt
│   └── repository/
│       ├── AuthRepository.kt
│       └── ProductRepository.kt
├── ui/
│   ├── screens/
│   │   ├── LoginScreen.kt
│   │   ├── RegisterScreen.kt
│   │   ├── ProductListScreen.kt
│   │   └── ProductFormScreen.kt
│   └── viewmodel/
│       ├── AuthViewModel.kt
│       ├── AuthViewModelFactory.kt
│       ├── ProductViewModel.kt
│       └── ProductViewModelFactory.kt
├── navigation/
│   └── NavGraph.kt
└── MainActivity.kt
```

## 🚀 Configuración

### Requisitos Previos
- Android Studio (versión reciente)
- Cuenta de Firebase
- Android SDK mínimo: 24
- Android SDK objetivo: 36

### Pasos de Instalación

1. **Clonar o descargar el proyecto**

2. **Configurar Firebase**:
   - Ve a [Firebase Console](https://console.firebase.google.com/)
   - Crea un nuevo proyecto o selecciona uno existente
   - Agrega una aplicación Android con package name: `edu.pe.tecsup.productmanager`
   - Descarga el archivo `google-services.json`
   - Coloca el archivo en `app/google-services.json`
   - Habilita Authentication (Email/Password) en Firebase Console
   - Crea una base de datos Firestore

3. **Sincronizar el proyecto**:
   - Abre el proyecto en Android Studio
   - Haz clic en "Sync Now" cuando aparezca la notificación
   - Espera a que se descarguen todas las dependencias

4. **Ejecutar la aplicación**:
   - Conecta un dispositivo Android o inicia un emulador
   - Haz clic en "Run" o presiona Shift+F10

Para más detalles sobre la configuración de Firebase, consulta `INSTRUCCIONES_FIREBASE.txt`.

## 📚 Documentación

- **conceptos.txt**: Explicación detallada de MVVM, Firebase Auth, Firestore, Jetpack Compose y CRUD
- **IA_EXPLICACION.txt**: Explicación del uso responsable de IA en el desarrollo del proyecto
- **INSTRUCCIONES_FIREBASE.txt**: Guía paso a paso para configurar Firebase

## 🎯 Características Técnicas

### Operaciones CRUD
- **Create**: Agregar nuevos productos a Firestore
- **Read**: Leer productos en tiempo real usando Flow
- **Update**: Actualizar productos existentes
- **Delete**: Eliminar productos de Firestore

### Validaciones
- Campos obligatorios (nombre del producto, email, contraseña)
- Validación de coincidencia de contraseñas en registro
- Validación de tipos de datos (precio, stock)

### Manejo de Estado
- StateFlow para estado observable
- UI State pattern para manejo de estados
- Manejo de errores y estados de carga

## 📱 Pantallas

1. **LoginScreen**: Pantalla de inicio de sesión
2. **RegisterScreen**: Pantalla de registro
3. **ProductListScreen**: Lista de productos del usuario
4. **ProductFormScreen**: Formulario para crear/editar productos

## 🔒 Seguridad

- Autenticación requerida para acceder a la aplicación
- Los usuarios solo pueden ver y editar sus propios productos
- Validación de datos en cliente y servidor (Firestore Rules)

## 👨‍💻 Autor

Proyecto desarrollado como examen final.

## 📄 Licencia

Este proyecto es de uso educativo.

