package calculadora;
public class Main {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        int resultado1 = calc.somar(10, 20);
        System.out.println("Soma de dois inteiros: " + resultado1);

        int resultado2 = calc.somar(5, 15, 25);
        System.out.println("Soma de três inteiros: " + resultado2);

        double resultado3 = calc.somar(12.5, 7.3);
        System.out.println("Soma de dois doubles: " + resultado3);
    }
}