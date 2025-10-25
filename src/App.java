public class App {
    public static void main(String[] args) throws Exception {
        int num = 0;
        int contador = 0;
        boolean correcto = false;
        while (!correcto) {
            try {
            System.out.println(
                    "Por favor, vaya introduciendo números. El programa terminará cuando la suma de los números sea mayor que 10000.");
            num = Integer.parseInt(System.console().readLine());
            correcto = true;
            } catch (NumberFormatException ex){
                System.out.println("Introduze un número.");
            } catch (Exception e){
                System.out.println("Ha ocurrido un error inesperado.");
            }
        }
        int n = num;
        while (n <= 10000){
            num = Integer.parseInt(System.console().readLine());
            n += num;
            contador++;
        }
        System.out.println("Ha introducido un total de "+contador+" números.");
        System.out.println("La suma total es de "+n+".");
        System.out.println("La media es de "+(float)(n/contador));
    }
}
