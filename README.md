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