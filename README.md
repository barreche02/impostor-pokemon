# Impostor Pokémon

![Android](https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=black) ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![Firebase](https://img.shields.io/badge/Firebase-DD2C00?style=flat-square&logo=firebase&logoColor=white) ![Estado](https://img.shields.io/badge/Estado-En_desarrollo-F2B705?style=flat-square)

Juego multijugador para Android de deducción y engaño. Hasta 30 jugadores comparten un mapa y casi todos conocen el Pokémon de la ronda. Uno es del **Team Rocket**: no sabe cuál es, tiene que disimular y va contagiando a los demás. ¿Aguantarán los inocentes hasta que acabe el tiempo?

## Cómo se juega

1. **Reparto.** Al empezar, la app elige al azar a un jugador del Team Rocket. Los demás, los inocentes, reciben el Pokémon de la ronda.
2. **Mapa.** Todos se mueven por un mapa visto desde arriba mientras corre el cronómetro.
3. **Encuentro.** Cuando dos jugadores interactúan, aparecen cuatro Pokémon. Dos tienen algo que ver con el de la ronda y dos no. Cada uno elige el suyo.
4. **Sospecha.** Cada jugador ve qué ha elegido el otro, y los inocentes pueden votar si creen que es inocente o del Team Rocket.

### Qué pasa al votar

| Tu voto | Si era inocente | Si era del Team Rocket |
|---|---|---|
| **Inocente** | No pasa nada | Te contagia y pasas a su bando |
| **Team Rocket** | Se añade tiempo al cronómetro | Se queda un rato sin poder contagiar |

Acusar sin estar seguro sale caro: más tiempo en el cronómetro son más oportunidades para el Team Rocket.

### Quién gana

- **Inocentes:** ganan si el cronómetro llega a cero y queda al menos uno sin contagiar.
- **Team Rocket:** gana si contagia a todos antes de que acabe el tiempo.

> Las reglas pueden cambiar mientras probamos el juego.

## Qué hace la app ahora

El juego todavía no se puede jugar. Lo que ya funciona es la entrada a la app:

```
Inicio de sesión  ──►  Selector de personajes
      │
      └──►  Crear cuenta
```

| Pantalla | Qué hace |
|---|---|
| **Inicio de sesión** | Entras con tu usuario y contraseña. Hay que aceptar los términos y condiciones, que se pueden leer desde un enlace. |
| **Crear cuenta** | Eliges un nombre de usuario (de 3 a 20 letras, números, `.`, `-` o `_`) y una contraseña de al menos 6 caracteres. |
| **Selector de personajes** | Una cuadrícula con 30 Pokémon: los tres iniciales de cada generación, de la 1 a la 9, más Pikachu, Eevee y Riolu. |

Cada pantalla tiene su música de fondo, que suena en bucle.

### Capturas

| Inicio de sesión | Términos y condiciones | Crear cuenta | Selector de personajes |
|:---:|:---:|:---:|:---:|
| <img src="docs/capturas/inicio-sesion.jpg" width="200" alt="Pantalla de inicio de sesión"> | <img src="docs/capturas/terminos.jpg" width="200" alt="Ventana con los términos y condiciones"> | <img src="docs/capturas/crear-cuenta.jpg" width="200" alt="Pantalla para crear una cuenta"> | <img src="docs/capturas/selector-personajes.jpg" width="200" alt="Cuadrícula de Pokémon con Charmander elegido"> |

## Estado

**Hecho**

- [x] Pantallas de inicio de sesión y creación de cuenta
- [x] Términos y condiciones
- [x] Cuentas de usuario en Firebase
- [x] Selector de personajes
- [x] Música de fondo

**Por hacer**

- [ ] Guardar en Firebase el Pokémon elegido
- [ ] Sala de espera para reunir a los jugadores (diseño en `lobby.xml`, sin conectar todavía)
- [ ] Mapa en vista cenital con todos los jugadores
- [ ] Cronómetro y reparto de roles
- [ ] Encuentros y votaciones
- [ ] Contagio y final de la partida

**Por decidir**

- Si el impostor empieza sin información o con una pista

## Cómo abrir el proyecto

Necesitas [Android Studio](https://developer.android.com/studio) y un móvil o emulador con Android 7.0 o superior.

1. Clona el repositorio:
   ```
   git clone https://github.com/barreche02/impostor-pokemon.git
   ```
2. En Android Studio, elige **File → Open** y abre la carpeta `impostor-pokemon`.
3. Espera a que Gradle descargue las dependencias. Android Studio crea solo el archivo `local.properties` con la ruta de tu SDK.
4. Pulsa **Run ▶** con un emulador o un móvil conectado.

### Firebase

La app ya está conectada al proyecto de Firebase del equipo con `app/google-services.json`, así que no hace falta configurar nada para ejecutarla. Si alguna vez se cambia de proyecto de Firebase:

1. En la consola de Firebase, añade una app Android con el paquete `com.example.proyecto_pokemon` y descarga su `google-services.json` en la carpeta `app/`.
2. En **Authentication → Sign-in method**, activa **Correo electrónico/contraseña**.
3. En **Realtime Database → Reglas**, pega el contenido de [`database.rules.json`](database.rules.json) y pulsa **Publicar**.

El jugador solo escribe un nombre de usuario, pero Firebase Authentication necesita un correo. Por eso la app convierte el nombre en un correo interno que no existe: `ash` pasa a ser `ash@proyectopokemon.app`. La contraseña la guarda Firebase. En la base de datos solo se guarda el nombre del jugador, en `usuarios/<id>`, y las reglas impiden que un jugador lea los datos de otro.

## Estructura del código

```
app/src/main/
├── java/com/example/proyecto_pokemon/
│   ├── MainActivity.java       Inicio de sesión y términos y condiciones
│   ├── CrearCuenta.java        Registro de cuentas nuevas
│   ├── SelectorPJ.java         Selector de personajes
│   ├── Personaje.java          Un Pokémon del selector: nombre e imagen
│   ├── PersonajeAdapter.java   Dibuja la cuadrícula y marca el elegido
│   ├── Usuario.java            Datos del jugador que se guardan en Firebase
│   ├── FirebaseHelper.java     Acceso a Firebase y mensajes de error
│   └── MusicaManager.java      Música de fondo compartida entre pantallas
└── res/
    ├── layout/                 Diseño de cada pantalla
    ├── drawable/               Imágenes de los Pokémon, fondo y logo
    ├── raw/                    Música de fondo (.ogg)
    └── values/strings.xml      Textos de la app, incluidos los términos

docs/capturas/                  Capturas de pantalla de este README
```

## Tecnología

| Parte | Con qué |
|---|---|
| Aplicación | Java 11, en Android Studio, con Gradle (Kotlin DSL) |
| Android | Mínimo Android 7.0 (API 24), compilado para API 37 |
| Interfaz | Editor visual de Android Studio y recursos gráficos públicos |
| Cuentas de usuario | Firebase Authentication |
| Datos de la partida | Firebase Realtime Database |

## Autoría

Proyecto en equipo de estudiantes de Desarrollo de Aplicaciones Multiplataforma (DAM), en el que participa [Roberto Fernández Sánchez](https://github.com/barreche02).

## Créditos

- **Música:** pistas de *Pokémon Rojo Fuego y Verde Hoja*, ya preparadas para sonar en bucle, sacadas de [ENLS's Pre-Looped Music Library](https://www.enls.eu/prelooped/).

## Aviso

Proyecto de aficionados sin ánimo de lucro, sin relación con Nintendo, Game Freak ni The Pokémon Company. Pokémon y Team Rocket son marcas de sus propietarios, y las imágenes y la música pertenecen a sus autores.

## Licencia

El código propio está bajo la [licencia MIT](LICENSE). No cubre las imágenes ni la música de Pokémon, que pertenecen a sus autores.
