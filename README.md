# JapanEasy 🎌

App Android para aprender a leer **hiragana** mediante reconocimiento de símbolos. El usuario ve un símbolo japonés y debe elegir su lectura correcta entre tres opciones.

---

## Capturas de pantalla

| Bienvenida | Menú | Quiz | Resultado | Tabla Hiragana |
|---|---|---|---|---|
| Ingreso de nombre | Selección de dificultad | Símbolo + 3 opciones | Score y estrellas | 46 símbolos con progreso |

---

## Características

- **3 niveles de dificultad** con pool de símbolos y cantidad de preguntas distintos
- **Timer con presión de tiempo** — responder más rápido da más puntos
- **Feedback inmediato** visual por respuesta (verde = correcto, rojo = incorrecto)
- **Mejor puntaje por dificultad** guardado localmente
- **Progreso de desbloqueado** — los símbolos vistos quedan marcados con ✓ en la tabla
- **Perfil de usuario** persistente con nombre y estadísticas
- Diseño oscuro temático japonés (navy + crimson)

---

## Dificultades

| Nivel | Símbolos en pool | Preguntas | Tiempo límite |
|-------|-----------------|-----------|---------------|
| 🌸 Fácil | 3 | 7 | 120 s |
| ⛩️ Medio | 6 | 10 | 180 s |
| 🗡️ Difícil | 9 | 10 | 240 s |

---

## Sistema de puntuación

```
Score = (respuestas_correctas × 100) + (segundos_restantes × 2)
```

Ejemplo: 7/7 correctas con 80 segundos restantes → `700 + 160 = 860 pts`

---

## Tecnologías

- **Kotlin** — lenguaje principal
- **Jetpack Compose** — UI declarativa
- **Navigation Compose** — navegación entre pantallas
- **SharedPreferences** — persistencia local de progreso
- **Material 3** — componentes y theming

---

## Requisitos

- Android Studio Hedgehog (2023.1.1) o superior
- Android SDK 34
- Dispositivo o emulador con **API 24** (Android 7.0) o superior

---

## Cómo abrir el proyecto

1. Clonar o descargar la carpeta `japaneasy/`
2. Abrir **Android Studio** → `File > Open` → seleccionar la carpeta raíz
3. Esperar que Gradle sincronice y descargue dependencias
4. Ejecutar con **Run ▶** en emulador o dispositivo físico

---

## Estructura del proyecto

```
app/src/main/
├── java/com/japaneasy/
│   ├── MainActivity.kt
│   ├── data/
│   │   ├── HiraganaData.kt      # 46 símbolos, enum Difficulty, buildQuestions()
│   │   └── UserPreferences.kt   # SharedPreferences wrapper
│   ├── navigation/
│   │   └── NavGraph.kt          # Rutas y flujo de navegación
│   └── ui/
│       ├── screens/
│       │   ├── WelcomeScreen.kt
│       │   ├── MenuScreen.kt
│       │   ├── QuizScreen.kt
│       │   ├── ResultScreen.kt
│       │   └── HiraganaChartScreen.kt
│       └── theme/
│           ├── Color.kt
│           ├── Theme.kt
│           └── Type.kt
└── res/
    ├── drawable/                # Íconos del launcher
    ├── mipmap-anydpi-v26/       # Adaptive icons
    └── values/
        ├── strings.xml
        └── themes.xml
```

---

## Tabla Hiragana cubierta

La app incluye los **46 caracteres** básicos del hiragana:

| Grupo | Símbolos |
|-------|----------|
| Vocales | あ い う え お |
| K | か き く け こ |
| S | さ し す せ そ |
| T | た ち つ て と |
| N | な に ぬ ね の |
| H | は ひ ふ へ ほ |
| M | ま み む め も |
| Y | や ゆ よ |
| R | ら り る れ ろ |
| W | わ を |
| N final | ん |

---

## Progreso del usuario

Cada símbolo que aparezca en una partida queda **desbloqueado** permanentemente en la tabla de hiragana, marcado con un ✓ verde. El objetivo es dominar los 46.

```
0 / 46  →  "¡Empieza a jugar!"
23 / 46 →  "¡Vas a la mitad!"
46 / 46 →  "¡Dominas el hiragana!"
```

---

## Licencia

MIT
