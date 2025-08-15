import java.util.Scanner;

public class temperaturaEafins {
 public static void main(String[]args) {
   Scanner sc=new Scanner(System.in);
//Entrada
System.out.print("Digite a temperatura em Celsius:");
double celsius=sc.nextDouble();
//Converções 
double Fahrenheit=(celsius*9/5)+32;
double Kelvin=celsius+273.15;
//Saída formatada
System.out.println("\ntemperatura em Celsius:"+celsius+"°C");
System.out.println("Temperatura em Fahrenheit:"+Fahrenheit+"°F");
System.out.println("Temperatura em Kelvin:"+Kelvin+"K");
sc.close();
}
}
