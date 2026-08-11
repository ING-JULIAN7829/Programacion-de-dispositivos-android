# Clase 6 Ago - ListView de Ciudades (Kotlin / Android)

Documentación de estudio de la sesión: conceptos aprendidos organizados por cada funcionalidad implementada en `MainActivity`.

---

## 0. Clonar el proyecto desde GitHub

**Pasos:**
1. Copiar la URL del repo desde el botón "Code" en GitHub.
2. Android Studio → `File > New > Project from Version Control` (o "Get from VCS" en la pantalla de bienvenida).
3. Pegar la URL, elegir carpeta local, clonar.
4. Esperar el Gradle Sync automático.
5. Revisar el README del repo por si falta configuración (SDK, `local.properties`, API keys que no se suben por `.gitignore`).

**Nota:** repos privados requieren un token de acceso personal (PAT), GitHub ya no acepta contraseña normal para Git.

---

## 1. Estructura base del proyecto

**Conceptos vistos:**

| Concepto | Qué hace |
|---|---|
| `lateinit var` | Declara una variable sin inicializarla de inmediato. Se usa cuando el valor real solo existe después de `onCreate` (ej. las vistas del layout). |
| `findViewById<Tipo>(R.id.algo)` | Conecta una variable de Kotlin con un elemento definido en el XML del layout. |
| `class MainActivity : AppCompatActivity(), View.OnClickListener` | La Activity implementa directamente la interfaz de clics, en vez de usar un lambda. Obliga a definir `override fun onClick(...)`. |
| `ArrayAdapter<String>` | Traductor entre una lista de datos (`MutableList<String>`) y las vistas visuales que muestra un `ListView`. Un `ListView` nunca muestra datos directamente, siempre necesita un adapter. |
| `notifyDataSetChanged()` | Le avisa al adapter que los datos de la lista cambiaron para que vuelva a dibujar el `ListView`. Es la forma correcta de refrescar — **no** volver a llamar `setAdapter()`. |
| `WindowInsets` (edge-to-edge) | Código autogenerado por Android Studio para que el contenido no quede tapado por la barra de estado/navegación del celular. No relacionado con la lógica de negocio. |

---

## 2. Funcionalidad: limpiar el EditText después de agregar

**Problema de origen:** en JavaScript, `input.value = ''` funciona porque `value` es una propiedad simple. En Android, `EditText` no tiene esa propiedad directa.

**Conceptos vistos:**

- `etCiudad.text` devuelve un objeto `Editable`, no un `String` plano.
- `etCiudad.text.clear()` → le pide al `Editable` que se vacíe a sí mismo.
- `etCiudad.setText("")` → método que sí acepta un `String` directo y lo asigna.
- `R.id.algo` **no** es una forma de leer/escribir el valor de una vista — solo sirve como identificador para `findViewById`.

---

## 3. Funcionalidad: evitar campos vacíos

**Conceptos vistos:**

- `.isEmpty()` / `.isNotEmpty()` → revisa si el string no tiene ningún caracter.
- `.isBlank()` / `.isNotBlank()` → revisa lo mismo, pero también considera como "vacío" un string que solo tiene espacios. Más robusto para validar input de usuario.
- `Toast.makeText(this, "mensaje", Toast.LENGTH_SHORT).show()` → mensaje flotante para dar feedback rápido sin necesidad de un diálogo completo.
- **Error importante corregido:** mostrar el `Toast` no detiene la ejecución por sí solo. Sin un `return` (o estructura equivalente), el código sigue de largo y agrega el campo vacío igual.

---

## 4. Funcionalidad: evitar ciudades duplicadas

**Conceptos vistos:**

- Recorrido manual con `for (elemento in lista)` para comparar el input contra cada ciudad ya guardada.
- `.equals(otroString, ignoreCase = true)` → compara dos strings ignorando mayúsculas/minúsculas ("bogota" y "Bogota" cuentan como iguales).
- **Shadowing de variables:** usar el mismo nombre (`ciudad`) para la variable del input y la variable del `for` hace que, dentro del loop, la de afuera quede "tapada" y no se pueda referenciar. Se resuelve usando nombres distintos.
- `return` dentro de un `for` clásico corta la ejecución de **toda la función** que lo contiene (no solo el loop) — comportamiento distinto a un `break`. Es justo lo que se necesita para no seguir ejecutando `add()` tras detectar un duplicado.
- Nota aparte: `forEach` (versión lambda) maneja `return` distinto — puede requerir `return@forEach` en ciertos contextos, aunque dentro de un listener simple se comporta igual que en un `for` normal.
- Alternativas más idiomáticas para investigar después: `.contains()`, `.any { }`.

---

## 5. Funcionalidad: eliminar ciudad seleccionada (con confirmación)

**Conceptos vistos:**

| Concepto | Qué hace |
|---|---|
| `AdapterView.OnItemClickListener` | Interfaz distinta a `View.OnClickListener`, específica para detectar clics sobre un ítem dentro de un `ListView`. |
| `onItemClick(parent, view, position, id)` | Método que se debe implementar. El parámetro `position` (Int) indica qué ítem de la lista fue tocado. |
| `listCiudades[position]` | Acceso por índice para obtener el string exacto correspondiente al ítem tocado. |
| `AlertDialog.Builder(this)` | Construye un diálogo de confirmación con título, mensaje y botones. |
| `.setPositiveButton("Sí") { dialog, which -> ... }` | Lambda que se ejecuta al confirmar — ahí va la lógica de borrado. |
| `.setNegativeButton("No") { dialog, which -> dialog.dismiss() }` | Cierra el diálogo sin hacer nada más. |
| `.show()` | Muestra el diálogo ya construido. |
| `listCiudades.remove(valor)` | Elimina un elemento de una `MutableList` por valor. Existe también `.removeAt(indice)` para eliminar por posición — más preciso si pudieran existir duplicados. |
| String templates (`"${variable}"`) | Forma idiomática en Kotlin de insertar variables dentro de un string, preferida sobre concatenación con `+`. |

**Errores corregidos en el proceso:**
- Comillas simples (`'Si'`) son solo para `Char`, no sirven para strings — deben ser comillas dobles (`"Si"`).
- `ciudadSeleccionada` ya es un `String` (viene de `listCiudades[...]`), no tiene `.text` — esa propiedad es exclusiva de `EditText`.
- El método correcto es `notifyDataSetChanged()` (no `notifyDataSetChanger()`), y vive en el **adapter** (`adapterCiudades`), no en el `ListView` (`lvCiudades`).

---

## Imports nuevos usados en la sesión

```kotlin
import android.widget.Toast
import android.widget.AdapterView
import androidx.appcompat.app.AlertDialog
```

---

## Resumen de aprendizajes clave

1. Android no tiene equivalente directo a `input.value` de JS — hay que usar métodos específicos de cada tipo de vista.
2. Un `ListView` siempre depende de un `Adapter`; los cambios en los datos requieren `notifyDataSetChanged()` explícito.
3. `return` dentro de un `for` corta la función completa, no solo el loop — diferencia importante frente a otros lenguajes.
4. El shadowing de variables puede ocultar sin querer una variable necesaria — cuidado con reusar nombres en loops.
5. `AlertDialog.Builder` es el patrón estándar para pedir confirmación antes de una acción destructiva (como eliminar).