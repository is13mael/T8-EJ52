public class Funciones {
    public static int aleatorioDeArray(int[] a){
        if (a.length == 0) {
            throw new IllegalArgumentException("El array no puede estar vacío");
        }

        int indice = (int)(Math.random() * a.length);
        return a[indice];
    }

    public static void imprimirArray(int[] array){
        System.out.print("{ ");
        for(int i = 0; i < array.length; i++){
            System.out.print(array[i]);
            if (i < array.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" }");
    }
}
