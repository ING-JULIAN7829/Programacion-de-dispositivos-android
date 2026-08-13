# Clase 13 Ago - Spinner de Países (Kotlin / Android)

Documentación de estudio: qué se aprendió hoy, más un resumen rápido de conceptos base para repasar siempre.

---

## Qué se hizo hoy

Réplica del ejercicio de ciudades (`ListView`), pero usando un **`Spinner`** — el equivalente en Android al `<select>` de HTML — para mostrar países en un desplegable en vez de una lista completa en pantalla.

---

## Concepto nuevo: `Spinner`

| Elemento | Qué es |
|---|---|
| `Spinner` | Componente de menú desplegable, equivalente al `<select>` de HTML. Muestra una opción a la vez, con las demás ocultas hasta que el usuario despliega. |
| `ArrayAdapter` | **Mismo adapter que ya usaste con `ListView`.** Un `Spinner` tampoco muestra datos directamente, también necesita un adapter que traduzca la lista a vistas. |
| `android.R.layout.simple_list_item_1` | Layout genérico de Android usado aquí. Existe una versión más específica para Spinners (`simple_spinner_item` / `simple_spinner_dropdown_item`) que se ve más acorde al componente, aunque `simple_list_item_1` también funciona. |
| `adaptePaises.notifyDataSetChanged()` | Idéntico a como se usa en `ListView`: le avisa al adapter que los datos cambiaron para redibujar el `Spinner`. |

**Conclusión clave:** `ListView` y `Spinner` comparten el mismo patrón de trabajo (Adapter + notify). Aprender uno te da el otro casi gratis.

---

## Bug encontrado hoy: lambda vacío vs. listener de clase

```kotlin
// ❌ No hace nada — lambda que solo devuelve la Activity, sin lógica
btAdicionar.setOnClickListener { this }

// ✅ Correcto — usa la clase como listener, ejecuta override fun onClick(...)
btAdicionar.setOnClickListener(this)
```

**Por qué pasa:** `setOnClickListener(this)` (sin llaves) delega el clic al método `onClick` que la clase implementa via `View.OnClickListener`. `setOnClickListener { ... }` (con llaves) es un lambda — un bloque de código aparte que no tiene relación con `onClick` a menos que ahí mismo escribas la lógica.

**Regla práctica:** si tu clase ya implementa `View.OnClickListener` y tiene su propio `onClick`, usa el listener sin llaves. Si prefieres lambda, escribe la lógica completa dentro de las llaves y no necesitas la interfaz ni el `override`.

---

## Resumen rápido — Conceptos base para recordar siempre

### Conexión vista ↔ código
- `findViewById<Tipo>(R.id.algo)` conecta el XML con Kotlin.
- `lateinit var` para vistas: se inicializan después, en `onCreate`.

### Listas + Adapter (ListView y Spinner)
- Ninguno de los dos muestra datos directo — siempre pasa por un `Adapter`.
- Cambios en la lista de datos → siempre seguido de `adapter.notifyDataSetChanged()`.

### Validaciones de texto
- `.isBlank()` / `.isNotBlank()` → vacío o solo espacios (mejor que `.isEmpty()` para input de usuario).
- `Toast.makeText(this, "mensaje", Toast.LENGTH_SHORT).show()` → feedback rápido al usuario.
- **Mostrar un Toast no detiene la función.** Si necesitas cortar la ejecución, hace falta un `return` explícito después.

### Loops y comparación
- `for (x in lista)` + `return` corta **toda la función**, no solo el loop (distinto a otros lenguajes).
- `.equals(otro, ignoreCase = true)` para comparar strings sin importar mayúsculas/minúsculas.
- Cuidado con el shadowing: no reuses el mismo nombre de variable dentro y fuera del loop.

### Listeners
- `setOnClickListener(this)` → usa la clase como listener (requiere `implements View.OnClickListener` + `override fun onClick`).
- `setOnClickListener { ... }` → lambda con la lógica adentro, sin necesidad de interfaz.
- No mezclar ambos estilos sin querer (como el bug de hoy).

### EditText
- No tiene una propiedad `.value` como JS. Usa `.text.toString()` para leer, `.setText("")` o `.text.clear()` para limpiar.

### Git básico
- `Fetch` = mirar qué hay en el remoto, sin tocar nada local.
- `Pull` = Fetch + Merge, sí trae y mezcla los cambios a tu rama actual.
- Commits pequeños y descriptivos > un commit gigante al final.