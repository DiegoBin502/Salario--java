import java.util.Scanner;

public class SalarioEmpleado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el salario base del empleado: Q");
        double salarioBase = sc.nextDouble();

        double descuentoIGSS = salarioBase * 0.0483;
        double descuentoIRTRA = salarioBase * 0.01;

        double salarioLiquido = salarioBase - (descuentoIGSS + descuentoIRTRA);

        System.out.println("\n--- Detalle del Salario ---");
        System.out.printf("Salario Base: Q%.2f%n", salarioBase);
        System.out.printf("Descuento IGSS (4.83%%): Q%.2f%n", descuentoIGSS);
        System.out.printf("Descuento IRTRA (1.0%%): Q%.2f%n", descuentoIRTRA);
        System.out.printf("Salario Líquido: Q%.2f%n", salarioLiquido);
    }
}