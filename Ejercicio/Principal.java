public class Principal {

    public static void main(String[] args) {

        Puerto op = new Puerto();

        op.llenarMatriz(5);
        System.out.println("CONTENEDORES:");
        op.mostrarMatriz();

        System.out.println("\nPESO TOTAL:");
        op.pesoTotal();

        System.out.println("\nAGRUPACIÓN POR ORIGEN:");
        op.agruparOrigenes();
    }
}