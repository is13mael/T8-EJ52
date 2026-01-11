public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Cuántos números introducirás: ");
        int numero = Integer.parseInt(System.console().readLine());

        int[] a = new int[numero];

        for(int i = 0; i < numero; i++){
            System.out.print("Introduce el número " + (i + 1) + ": ");
            a[i] = Integer.parseInt(System.console().readLine());
        }

        System.out.printf("%nArray Introducido: ");
        Funciones.imprimirArray(a);

        int aleatortio = Funciones.aleatorioDeArray(a);

        System.out.println("Número aleatorio del array: " + aleatortio);
    }
}
