# Impostor Pokémon

![Android](https://img.shields.io/badge/Android-3DDC84?style=flat-square&logo=android&logoColor=black) ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![Firebase](https://img.shields.io/badge/Firebase-DD2C00?style=flat-square&logo=firebase&logoColor=white) ![Estado](https://img.shields.io/badge/Estado-En_desarrollo-F2B705?style=flat-square)

Juego multijugador para Android de deducción y engaño. Hasta 30 jugadores comparten un mapa y casi todos conocen el Pokémon de la ronda. Uno es del **Team Rocket**: no sabe cuál es, tiene que disimular y va contagiando a los demás. ¿Aguantarán los inocentes hasta que acabe el tiempo?

## Cómo se juega

1. **Reparto.** Al empezar, la app elige al azar a un jugador del Team Rocket. Los demás, los inocentes, reciben el Pokémon de la ronda.
2. **Mapa.** Todos se mueven por un mapa visto desde arriba mientras corre el cronómetro.
3. **Encuentro.** Cuando dos jugadores interactúan, aparecen cuatro Pokémon. Dos tienen algo que ver con el de la ronda y dos no. Cada uno elige el suyo.
4. **Sospecha.** Cada jugador ve qué ha elegido el otro, y los inocentes pueden votar si creen que es inocente o del Team Rocket.

```mermaid
flowchart LR
    A["Reparto de roles"] --> B["Moverse por el mapa"]
    B --> C["Encuentro entre dos jugadores"]
    C --> D["Cada uno elige entre 4 Pokémon"]
    D --> E["Se ven las respuestas"]
    E --> F{"¿Inocente o Team Rocket?"}
    F --> B
```

### Qué pasa al votar

| Tu voto | Si era inocente | Si era del Team Rocket |
|---|---|---|
| **Inocente** | No pasa nada | Te contagia y pasas a su bando |
| **Team Rocket** | Se añade tiempo al cronómetro | Se queda un rato sin poder contagiar |

Acusar sin estar seguro sale caro: más tiempo en el cronómetro son más oportunidades para el Team Rocket.

### Quién gana

Los inocentes ganan si el cronómetro llega a cero. La condición de victoria del Team Rocket todavía está por decidir.

> Las reglas pueden cambiar mientras probamos el juego.

## Estado

**Hecho**

- [x] Menú principal y pantallas de inicio de sesión
- [x] Base de datos en Firebase
- [x] Selector de personajes

**Por hacer**

- [ ] Mapa en vista cenital con todos los jugadores
- [ ] Cronómetro y reparto de roles
- [ ] Encuentros y votaciones
- [ ] Contagio y final de la partida

**Por decidir**

- Cómo gana el Team Rocket
- Si el impostor empieza sin información o con una pista

El código todavía no está publicado en este repositorio.

## Tecnología

| Parte | Con qué |
|---|---|
| Aplicación | Java, en Android Studio |
| Interfaz | Editor visual de Android Studio y recursos gráficos públicos |
| Cuentas de usuario | Firebase Authentication |
| Datos de la partida | Firebase Realtime Database |

## Autoría

Proyecto en equipo de estudiantes de Desarrollo de Aplicaciones Multiplataforma (DAM), en el que participa [Roberto Fernández Sánchez](https://github.com/barreche02).

## Aviso

Proyecto de aficionados sin ánimo de lucro, sin relación con Nintendo, Game Freak ni The Pokémon Company. Pokémon y Team Rocket son marcas de sus propietarios.
