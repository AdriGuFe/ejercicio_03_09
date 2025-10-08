public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("""
                Volumen de un cono
                ------------------
                Por favor, introduzca la altura (cm):  """);
        double altura = Double.parseDouble(System.console().readLine());
        System.out.print("Introduce el radio de la base (cm): ");
        double radio = Double.parseDouble(System.console().readLine());
        System.out.printf("El volumen del cono es de %.10f cm^3", (1/3.0)*Math.PI*radio*radio*altura);      
    }
}
