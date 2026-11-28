package Mini_Buscador_Productos;

public class TablaHash {
    // Tamano primo mayor a 10,000 para que quepan todos con espacio libre.
    // En la defensa en clase, cambialo a 10007 para observar como suben las colisiones.
    private final int TAM = 15013;
    private Producto[] tabla;
    private int totalElementos;
    private int totalColisiones;

    public TablaHash() {
        tabla = new Producto[TAM];
        totalElementos = 0;
        totalColisiones = 0;
    }

    public int funcionHash(int codigo) {
        // TODO 1: Calcula y retorna el indice usando Math.abs(codigo) % TAM
        return Math.abs(codigo) % TAM;
    }

    public void insertar(Producto p) {
        if (totalElementos >= TAM) {
            System.out.println("Error: La tabla hash esta llena.");
            return;
        }

        // TODO 2: Implementa Exploracion Lineal
        // 1. Calcula: int indice = funcionHash(p.getCodigo());
        int indice = funcionHash(p.getCodigo());
        // 2. Mientras tabla[indice] != null:
        while (tabla[indice] != null) {
            //    - Suma 1 a totalColisiones
            totalColisiones++;
            //    - Avanza circularmente: indice = (indice + 1) % TAM;
            indice = (indice + 1) % TAM;
        }
        // 3. Guarda el producto: tabla[indice] = p;
        tabla[indice] = p;
        // 4. Suma 1 a totalElementos
        totalElementos++;
    }

    public Producto buscar(int codigo) {
        // TODO 3: Implementa la busqueda con Exploracion Lineal
        // 1. Calcula: int indice = funcionHash(codigo);
        int indice = funcionHash(codigo);
        // 2. Crea un contador: int intentos = 0;
        int intentos = 0;
        // 3. Mientras tabla[indice] != null && intentos < TAM:
        while (tabla[indice] != null && intentos < TAM) {
            //    - Si tabla[indice].getCodigo() == codigo, retorna tabla[indice]
            if (tabla[indice].getCodigo() == codigo) {
                return tabla[indice];
            }
            //    - Avanza: indice = (indice + 1) % TAM;
            indice = (indice + 1) % TAM;
            //    - Suma 1 a intentos
            intentos++;
        }
        // 4. Si sale del ciclo, retorna null
        return null;
    }

    public int getTam() {
        return TAM;
    }

    public int getTotalElementos() {
        return totalElementos;
    }

    public int getTotalColisiones() {
        return totalColisiones;
    }
}
