# Mini-Buscador de Productos con Duelo de Búsquedas

Proyecto integrador de cierre de curso de la materia **Estructura de Datos (AED-1026)**
Instituto Tecnológico Superior de Xalapa · Docente: Víctor Hugo Vásquez Herrera

## Integrantes

- Pablo Ali Hinojosa de la Hidalga
- Jorge Angel Saldaña Morales
- Rey Arturo Acosta Varela

## Descripción

Programa de consola en Java que carga 10,000 productos y busca un código con tres métodos distintos para comparar su velocidad con `System.nanoTime()`:

- **Búsqueda Secuencial:** recorre el arreglo `Producto[]` de inicio a fin. O(n).
- **Búsqueda Binaria:** sobre el arreglo ordenado por código, divide el rango a la mitad en cada paso. O(log n).
- **Tabla Hash:** arreglo `Producto[]` de tamaño primo `TAM`, con la función `Math.abs(codigo) % TAM` y colisiones resueltas por **exploración lineal** (`indice = (indice + 1) % TAM`). O(1) en promedio.

Como pide la regla del proyecto, no se usa `HashMap`, `Hashtable` ni ninguna librería de búsqueda: todo está hecho con arreglos.

## Estructura del proyecto

```
Mini_Buscador_Productos/
└── src/
    └── Mini_Buscador_Productos/
        ├── Producto.java    # código, nombre y precio
        ├── TablaHash.java   # funcionHash(), insertar() y buscar() con exploración lineal
        └── Main.java        # menú, búsqueda secuencial, búsqueda binaria y duelo de velocidad
```

## Compilar y ejecutar

### Desde IntelliJ IDEA

1. Abrir la carpeta `Mini_Buscador_Productos` con *File → Open*.
2. Si IntelliJ avisa que no hay SDK, elegir un JDK 17 o superior en *File → Project Structure → Project*.
3. Abrir `src/Mini_Buscador_Productos/Main.java` y dar clic en el **▶** verde junto a `main`.

### Desde la terminal

```bash
git clone https://github.com/Pabmx11/Estructura-de-datos-ITSX.git
```

```bash
cd Estructura-de-datos-ITSX/Mini_Buscador_Productos
```

```bash
javac -d out src/Mini_Buscador_Productos/*.java
```

```bash
java -cp out Mini_Buscador_Productos.Main
```

## Uso

```
=== MINI-BUSCADOR DE PRODUCTOS ===
1. Cargar 10,000 productos de prueba
2. Ver los primeros 15 productos (para ver codigos de ejemplo)
3. Buscar producto (Duelo de Velocidad)
4. Ver estadisticas de la Tabla Hash
5. Salir
```

Primero hay que elegir la opción 1. Los códigos van del 1 al 30000; por ejemplo, `30000` existe y `99999` no.

Ejemplo de la opción 3 buscando `30000` (los tiempos cambian en cada ejecución):

```text
--- RESULTADOS DEL DUELO ---
Encontrado: Producto [Codigo=30000, Nombre=Producto #10000, Precio=$2514.75]
Indice inicial en Tabla Hash: [14987]
Tiempo Secuencial: 124375 ns
Tiempo Binaria: 1333 ns
Tiempo Tabla Hash: 875 ns
```

## Efecto del tamaño de la tabla

Resultados con los 10,000 productos que genera el programa:

| | TAM = 15013 | TAM = 10007 |
|---|---|---|
| Factor de carga (10000 / TAM) | 0.67 | 0.9993 |
| Casillas libres | 5,013 | 7 |
| Colisiones al insertar (opción 4) | 999 | 9,982 |
| Casillas revisadas, búsqueda exitosa (promedio) | 1.1 | 2.0 |
| Casillas revisadas, búsqueda fallida (promedio) | 3.1 | 4,978.5 |
| Peor búsqueda fallida | 8 | 9,978 |

Con TAM = 10007 la tabla queda casi llena y los productos que chocan forman bloques largos de casillas ocupadas. Una búsqueda que no encuentra el código tiene que recorrer el bloque hasta topar con uno de los 7 huecos libres, así que casi revisa la tabla completa y la tabla hash se comporta como una búsqueda secuencial.
