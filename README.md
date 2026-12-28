# S1.03 - Java Collections

**Descripción**: Ejercicios en Java para practicar las colecciones: crear, recorrer y ordenar datos con `ArrayList`, `HashSet` y `HashMap`.

## Tecnologías
- Java 21
- IntelliJ IDEA
- Git y GitHub (Gitflow + Conventional Commits)

## Instalación y ejecución
1. Clonar el repositorio: `git clone https://github.com/Amdrew-m/S1.03-collections.git`
2. Abrir la carpeta en IntelliJ IDEA.
3. Ejecutar la clase `Main` del ejercicio que se quiera probar.

---

## Nivel 1 - Ejercicio 1: Duplicados

### Enunciado
Crear una lista con los meses del año, dejando fuera agosto, e insertarlo después en su posición correcta. Convertir la lista en un `HashSet` para asegurar que no hay meses duplicados y recorrer la colección con un `for` y con un `Iterator`.

### Estructura
```
src/level1/exercise1/
├── Main.java               → ejecuta el programa
├── MonthDemo.java          → prueba los métodos de MonthService
├── model/
│   └── Month.java          → representa un mes, con su nombre
└── services/
    └── MonthService.java   → crea la lista, inserta agosto y la convierte en HashSet
```

### Salida esperada
La prueba de duplicados añade agosto dos veces a propósito:
```
13   → ArrayList: admite el agosto repetido
12   → HashSet: no lo admite
```

### Lo que he aprendido / decisiones
- `getMonths()` devuelve una copia de la lista, para que nadie pueda borrar o cambiar los datos originales desde fuera.
- En `Month` sobrescribí `equals()` y `hashCode()` para que dos meses sean iguales si tienen el mismo nombre. Sin ellos, el `HashSet` admitiría el mes repetido.
- El `HashSet` no guarda el orden en que se añaden los elementos. Por eso los meses salen desordenados al recorrerlo con el `Iterator`.


---

## Nivel 1 - Ejercicio 2: ListIterator

### Enunciado
Crear una lista de números enteros y recorrerla hacia atrás con un `ListIterator`, para obtener una segunda lista con los mismos números en orden inverso.

### Estructura
```
src/level1/exercise2/
├── Main.java               → ejecuta el programa
├── NumberDemo.java         → prueba los métodos de NumberService
└── services/
    └── NumberService.java  → crea la lista de números y la recorre para invertirla
```

### Salida esperada
```
[10, 20, 30, 40, 50]   → lista original
[50, 40, 30, 20, 10]   → lista invertida
```

### Lo que he aprendido / decisiones
Para invertir la lista sigo tres pasos:
1. **Colocar el cursor al final.** Por defecto, un `ListIterator` empieza al principio de la lista. Con `numbers.listIterator(numbers.size())` empieza detrás del último número, porque `size()` indica cuántos elementos hay.
2. **Recorrer hacia atrás.** Mientras `hasPrevious()` indique que queda algún número, `previous()` me lo da y retrocede una posición.
3. **Guardar cada número** en una lista nueva. Como los leo del último al primero, quedan en orden inverso.

Uso `size()` en lugar de escribir un 5 porque, si añado más números a la lista, el cursor seguirá empezando al final.




---

## Nivel 1 - Ejercicio 3: Capital Game

### Descripción
Juego de consola para adivinar capitales. Pregunta la capital de 10 países elegidos al azar y suma un punto por cada acierto.

### Funcionalidades
- Carga los países y sus capitales desde un fichero.
- Elige 10 países distintos en cada partida.
- Acepta las respuestas en mayúsculas o minúsculas.
- Muestra la puntuación final.
- Guarda el nombre y la puntuación sin borrar las partidas anteriores.

### Cómo se ejecuta
1. Abrir el proyecto en IntelliJ IDEA.
2. Comprobar que existe `resources/countries.txt`.
3. Ejecutar `src/level1/exercise3/Main.java`.
4. Escribir el nombre y responder en la consola. Las capitales se escriben como en el fichero, casi siempre en inglés (`Rome`, `Lisbon`).
5. Consultar el resultado en `resources/classificacio.txt`, que se crea al terminar la primera partida.

### Demo
```
Como te llamas?
Michelle
¿Cual es la capital de Spain?
Madrid
¡Correcto!
¿Cual es la capital de Armenia?
eaven
Incorrecto
...
Michelle, tu puntuacion es 8
```

### Estructura
```
resources/
└── countries.txt            → países y capitales
src/level1/exercise3/
├── Main.java                → une todas las piezas y arranca el juego
├── services/
│   ├── CountryService.java  → lee el fichero y almacena los países
│   ├── GameService.java     → reglas del juego: elige, comprueba y suma
│   └── RankingService.java  → guarda los resultados
└── ui/
    └── ConsoleUI.java       → habla con el usuario: pregunta y muestra
```

### Formato de `countries.txt`
Cada línea contiene un país y su capital:
```
Andorra Andorra_la_Vella
```
- El **espacio** separa el país de la capital.
- El **guion bajo** une las palabras de un mismo nombre. El programa lo cambia por un espacio al mostrar el país y al comprobar la respuesta.
- Es el fichero original del curso y contiene algunas capitales incorrectas, como `Georgia Atlanta`.

### Decisiones técnicas
- **`HashMap`**: cada país (clave) tiene su capital (valor), así que la encuentro directamente a partir del país.
- **Una responsabilidad por clase**: si cambian las reglas del juego, solo modifico `GameService`.
- **Excepciones**: si falta el fichero o no se puede guardar, el usuario ve un mensaje claro.
- **Líneas vacías**: se ignoran al leer, porque el fichero tiene una al final.

### Lo que he aprendido
A pasar de pseudocódigo a código: primero pienso los pasos en palabras y después los escribo en Java.

---

## Nivel 2 - Ejercicio 1: HashSet sin duplicados exactos

### Enunciado
Crear una clase `Restaurant` con nombre y puntuación, e implementar `equals()` y `hashCode()` para que un `HashSet` no admita dos restaurantes con el mismo nombre y la misma puntuación.

### Estructura
```
src/level2/exercise1/
├── Main.java                   → añade tres restaurantes y muestra si entran
├── model/
│   └── Restaurant.java         → representa un restaurante
└── services/
    └── RestaurantService.java  → guarda los restaurantes en un HashSet
```

### Salida esperada
```
true    → Restaurant A, 9
true    → Restaurant A, 7: mismo nombre, distinta puntuación
false   → Restaurant A, 9: duplicado exacto
```

### Lo que he aprendido / decisiones
- Dos restaurantes con el mismo nombre y distinta puntuación pueden estar en el `HashSet`. Si coinciden el nombre y la puntuación, el segundo es un duplicado: no entra y `add()` devuelve `false`.
- Para detectarlo, el `HashSet` usa `hashCode()` para saber dónde buscar y `equals()` para confirmar si ya hay uno igual. Por eso los dos métodos usan los mismos atributos: `name` y `score`.

---

## Nivel 2 - Ejercicio 2: Ordenación múltiple

### Enunciado
A partir de la clase `Restaurant` del ejercicio anterior, ordenar los restaurantes alfabéticamente por su nombre y, si coinciden, por puntuación en orden descendente.

### Estructura
```
src/level2/exercise2/
├── Main.java                   → añade tres restaurantes desordenados y los muestra ordenados
└── services/
    └── RestaurantService.java  → guarda los restaurantes en una lista y los ordena
```
La clase `Restaurant` se reutiliza desde `src/level2/exercise1/model/`.

### Salida esperada
```
Restaurant A, Puntuacion: 9
Restaurant A, Puntuacion: 7
Restaurant B, Puntuacion: 8
```

### Lo que he aprendido / decisiones
- **Lista y no `HashSet`:** el ejercicio pide ordenar. Un `HashSet` no guarda ningún orden, mientras que una lista mantiene cada elemento en su posición y se puede ordenar con `sort()`.
- **Dos restaurantes con el mismo nombre:** se compara la puntuación, y va antes el que tiene la mayor. Como Java ordena de menor a mayor por defecto, uso `reversed()` solo en la puntuación.
- **Lo que más me costó:** integrar varios conceptos nuevos a la vez: `Comparator`, `comparing()`, `thenComparing()` y `reversed()`. También confundía `Restaurant`, que es un solo restaurante, con `RestaurantService`, que guarda la lista de restaurantes.
