public class Main {
    public static void main(String[] args) {
        Saludo saludo = new Saludo();
        Despedida despedida = new Despedida();
        System.out.println(saludo.generarSaludo("Mundo"));
         System.out.println(saludo.generarSaludo("Version 1.0.0"));
        System.out.println(despedida.generarDespedida("Mundo"));
    }
}