import java.util.Random;

public class Puerto {

    private Contenedor[][] matriz = new Contenedor[10][10];
    private Random r = new Random();
    private String[] paises = {"Colombia", "Mexico", "Brasil", "Peru"};

    // Llenar matriz automáticamente
    public void llenarMatriz(int cantidad) {

        int creados = 0;

        for (int col = 0; col < 10 && creados < cantidad; col++) {

            for (int fila = 9; fila >= 0 && creados < cantidad; fila--) {

                if (matriz[fila][col] == null) {

                    double peso = 100 + r.nextInt(900); // peso aleatorio
                    String origen = paises[r.nextInt(paises.length)];

                    matriz[fila][col] = new Contenedor(peso, origen);
                    creados++;
                }
            }
        }
    }

    // Mostrar matriz
    public void mostrarMatriz() {

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (matriz[i][j] != null) {
                    System.out.println(matriz[i][j]);
                }
            }
        }
    }

    // Peso total
    public void pesoTotal() {

        double total = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (matriz[i][j] != null) {
                    total += matriz[i][j].getPeso();
                }
            }
        }

        System.out.println("Peso total: " + total);
    }

    // AGRUPAR ORIGENES
    public void agruparOrigenes() {

        int col = 0;
        int mex = 0;
        int bra = 0;
        int per = 0;

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {

                if (matriz[i][j] != null) {

                    String o = matriz[i][j].getOrigen();

                    if (o.equals("Colombia")) col++;
                    if (o.equals("Mexico")) mex++;
                    if (o.equals("Brasil")) bra++;
                    if (o.equals("Peru")) per++;
                }
            }
        }

        System.out.println("Colombia: " + col);
        System.out.println("Mexico: " + mex);
        System.out.println("Brasil: " + bra);
        System.out.println("Peru: " + per);
    }
}