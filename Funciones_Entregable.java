import java.util.Scanner;

public class Funciones_Entregable {
    static Scanner sc = new Scanner(System.in);
    static String continuar ="S";

    public static void main(String[] args){
        while (continuar.equalsIgnoreCase("S")){
            menu();
        }
        System.out.println("Gracias por usar el programa.");
    }
    public static void menu(){
        int opmenu;
        System.out.println("1. convertir decimales a binarios.");
        System.out.println("2. convertir binarios a decimales.");
        System.out.println("3. convertir decimales a octales.");
        System.out.println("4. convertir octales a decimales.");
        System.out.println("5. convertir decimales a hexadecimales.");
        System.out.println("6. convertir hexadecimales a decimales.");
        System.out.println("7. convertir romanos a decimales.");
        System.out.println("8. convertir decimales a romanos.");
        System.out.println(" Escoja algunas de estas opciones del 1 al 8");
        opmenu = sc.nextInt();
        sc.nextLine(); // Limpiar el buffer
        switch (opmenu) {
            case 1:
                decimalABinario();
                break;
            case 2:
                binarioADecimal();
                break;
            case 3:
                decimalAOctal();
                break;
            case 4:
                octalADecimal();
                break;
            case 5:
                decimalAHexadecimal();
                break;
            case 6:
                hexadecimalADecimal();
                break;
            case 7:
                romanoADecimal();
                break;
            case 8:
                decimalesARomano();
                break;
            default:
                System.out.println("Opción no válida. Por favor, elija una opción del 1 al 8.");
        }
        preguntarContinuar();
    }
    public static void preguntarContinuar(){
        System.out.println("¿Desea realizar otra conversión? (S/N)");
        continuar = sc.nextLine().toUpperCase();
        if(!continuar.equals("S")){
            continuar = "N";
        }
        System.out.println("-------------------------------");
    }
    public static void decimalABinario(){
        System.out.println("Ingrese un número decimal:");
        int num = sc.nextInt();
        sc.nextLine();

        if(num < 0){
            System.out.println("Por favor, ingrese un número decimal no negativo.");
            return;
        }
        String binario ="";
        while(num>0){
            int residuo = num % 2;
            binario = residuo + binario;
            num /= 2;
        }
        System.out.println("El número en binario es: " + binario);
    }
    public static void binarioADecimal(){
        System.out.println("Ingrese un numero binario: ");
        String binario = sc.nextLine();
        //Verificar que el numer solo contenga 0 y 1

        if(!binario.matches("[01]+")){
            System.out.println("Por favor, ingrese un número binario válido.");
        }else {
            int decimal = 0;
            int potencia = 1;
             //Recorrer el numero binario de derecha a izquierda
            for(int i = binario.length() - 1; i >= 0; i--){
                char digito = binario.charAt(i);
                if(digito == '1'){
                    decimal += potencia;
                }
                potencia *= 2;
            }
            System.out.println("El número binario es:  " + binario + " en decimal es: " + decimal);
        }
    }
    public static void decimalAOctal(){
        System.out.println("Ingrese un número para convertirlo de decimal a octal:");
        int num = sc.nextInt();
        sc.nextLine();

        if(num < 0){
            System.out.println("El numero es 0");
            return;
        }
        String octal ="";
        while(num>0){
            int residuo = num % 8;
            octal = residuo + octal;
            num /= 8;
        }
        System.out.println("El número en octal es: " + octal);
    }
    public static void octalADecimal(){
        System.out.println("Ingrese un número octal:");
        String octal = sc.nextLine();

        if(!octal.matches("[0-7]+")){
            System.out.println("Porfavor ingrese un numero valido");
            return;
        }
            int decimal = 0;
            int potencia = 1;
            boolean valido = true;

            //Recorrer el numero octal de derecha a izquierda
            for(int i = octal.length() - 1; i >= 0; i--){
                char digito = octal.charAt(i);
                int valor = Character.getNumericValue(digito);
                //Verificar que el digito sea valido en octal
                if(valor < 0 || valor > 7){
                    System.out.println("Por favor, ingrese un número octal válido.");
                    valido = false;
                    break;
            }
            decimal += valor * potencia;
            potencia *= 8;
        }
        if(valido){
            System.out.println("El número decimal es: " + decimal);
        }
        
    }
         public static void decimalAHexadecimal(){
          System.out.println("Ingrese un numero decimal para convertirlo a hexadeicmal");
        int num = sc.nextInt();
        sc.nextLine();

        if(num == 0){
            System.out.println("El número en hexadecimal es: 0");
            return;
        }
        String hexadecimal ="";

        while(num>0){
            int residuo = num % 16;
            char digito;
           // Si el residuo es mayor a 9, se convierte a letra A-F
            if(residuo < 10){
                digito = (char) ('0' + residuo);
            }else{
                digito = (char) ('A'+(residuo - 10));
            }
            hexadecimal = digito + hexadecimal;// Concatenar el dígito al inicio de la cadena
            num /= 16;
        }
        System.out.println("El número en hexadecimal es: " + hexadecimal);
    }
    public static void hexadecimalADecimal(){
        System.out.println("Ingrese un número hexadecimal:");
        String hexadecimal = sc.nextLine().toUpperCase();// Convertir a mayúsculas para facilitar la comparación

        int decimal = 0;
        int potencia = 1;
        boolean valido = true;

        //Recorrer el numero hexadecimal de derecha a izquierda
        for(int i = hexadecimal.length() - 1; i >= 0; i--){
            char digito = hexadecimal.charAt(i);
            int valor;

            //Convertir el dígito a su valor decimal
            if(digito >= '0' && digito <= '9'){
                valor = digito - '0';
            }else if(digito >= 'A' && digito <= 'F'){
                valor = digito - 'A' + 10;
            }else{
                System.out.println("Por favor, ingrese un número hexadecimal válido.");
                valido = false;
                break;
            }
            decimal += valor * potencia;
            potencia *= 16;
        }
        if(valido){
            System.out.println("El número en decimal es: " + decimal);
        }
    }
    public static void romanoADecimal(){
        System.out.println("Ingrese un número romano:");
        String romano = sc.nextLine().toUpperCase();

        int decimal = 0;

        for(int i = 0; i < romano.length(); i++){
            int valorActual = valorRomano(romano.charAt(i));
            char letra = romano.charAt(i);
            if(valorActual ==0){
                System.out.println("Por favor, ingrese un número romano válido.");
                return;
            }
            int valorSiguiente = 0;
            if(i + 1 < romano.length()){
                valorSiguiente = valorRomano(romano.charAt(i + 1));
            }
            if(valorActual < valorSiguiente){
                decimal -= valorActual;
        }else{
                decimal += valorActual;
            }
        }
        System.out.println("El número en decimal es: " + decimal);
    }
    
    public static int valorRomano(char letra){
        switch (letra){
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
            default:
                return 0;
        }
    }
    public static void decimalesARomano(){
        // Se solicita al usuario que ingrese un numero deciaml
        System.out.println("Ingrese un número decimal (1-3999):");
        int num = sc.nextInt();
        sc.nextLine();

        //validar que el numero este entre 1 y 3999
        if(num < 1 || num > 3999){
            System.out.println("Por favor, ingrese un número decimal entre 1 y 3999.");
            return;
        }
        StringBuilder romano = new StringBuilder();

        int[] valores = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] simbolos = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

        //Variable para construir el numero romano
        String resultado = "";
        //Recorrer los valores de mayor a menor

        for(int i = 0; i < valores.length; i++){
            while(num >= valores[i]){
                num -= valores[i];
                resultado += simbolos[i];
            }
        }
        System.out.println("El número en romano es: " + resultado);
    }
    
}

