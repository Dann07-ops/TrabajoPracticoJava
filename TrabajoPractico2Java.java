/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trabajopractico2.java;

import java.util.Scanner;


public class TrabajoPractico2Java {
    // Ejecicio 8
    /*public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        double precioFinal = precioBase + (precioBase * impuesto) - (precioBase * descuento);
        return precioFinal;
    }*/
    
    // Ejercicio 9 parte a. Método para calcular el costo de envío:
    
    /*public static double calcularCostoEnvio(double peso, String zona) {
        double tarifaPorKg;

        if (zona.equalsIgnoreCase("Nacional")) {
            tarifaPorKg = 5.0;
        } else if (zona.equalsIgnoreCase("Internacional")) {
            tarifaPorKg = 10.0;
        } else {
            System.out.println("Zona inválida. Se aplicará costo de envío 0.");
            return 0;
        }

        return peso * tarifaPorKg;
    }
    // Ejercicio 9 parte b. Método para calcular el total de la compra
    
    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }*/
    
    // Ejercicio 10 
    
    /*public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        return stockActual - cantidadVendida + cantidadRecibida;
    }*/
    
    
    // Ejercicio 11
    
   /* static double porcentajeDescuento = 0.10; // Variable Global
    
    public static void calcularDescuentoEspecial(double precio) {
        double descuentoAplicado = precio * porcentajeDescuento;
        double precioFinal = precio - descuentoAplicado;

        System.out.println("\n--- DESCUENTO ESPECIAL ---");
        System.out.println("Descuento aplicado: " + descuentoAplicado);
        System.out.println("Precio final con descuento: " + precioFinal);
    }*/
    
    // Ejercio 13
    
    public static void imprimirPrecios(double[] precios, int indice) {
        if (indice < precios.length) {
            System.out.printf("Precio: $%.2f%n", precios[indice]);
            imprimirPrecios(precios, indice + 1); // llamada recursiva
        }
    }
    

   
    public static void main(String[] args) {
/* 1. Verificación de Año Bisiesto.
Escribe un programa en Java que solicite al usuario un año y determine si es
bisiesto. Un año es bisiesto si es divisible por 4, pero no por 100, salvo que sea
divisible por 400.

     Scanner input = new Scanner (System.in);
     System.out.println("Ingrese un año (4 digitos): ");
     int anio = input.nextInt();
     
     if (anio % 4 == 0 && (anio % 100 != 0 || anio % 400 == 0)){
         
         System.out.println("El año " + anio + " es bisiesto");
         
     }else 
            System.out.println("El año " + anio + " no es bisiesto");*/


/* 2. Determinar el Mayor de Tres Números.
Escribe un programa en Java que pida al usuario tres números enteros y
determine cuál es el mayor.

    Scanner mayor = new Scanner (System.in);
    int a, b, c;
    System.out.println("Ingrese el primer numero: ");
    a = mayor.nextInt();
    
    System.out.println("Ingrese un segundo numero: ");
    b = mayor.nextInt();
    
    System.out.println("Ingrese el tercer y ultimo  numero: ");
    c = mayor.nextInt();
    
    if ( a > b && a > c ){
        System.out.println("El numero mayor es: " +a);
    }
    else if (b > a && b > c){
        System.out.println("El numero mayor es: " +b);
    }else if (c>b && c>a ){
            System.out.println("El numero mayor es: " +c);
    }else
            System.out.println("Todos los numeros son iguales ");*/


/* 3. Clasificación de Edad.
Escribe un programa en Java que solicite al usuario su edad y clasifique su
etapa de vida según la siguiente tabla:
Menor de 12 años: "Niño"
Entre 12 y 17 años: "Adolescente"
Entre 18 y 59 años: "Adulto"
60 años o más: "Adulto mayor"

    
   Scanner usuario = new Scanner (System.in);
   int edad;
   System.out.println("Ingrese su edad: ");
   edad = usuario.nextInt();
   
   if (edad <= 0 || edad >= 120){
    System.out.println("Edad no válida");
   }else if (edad < 12){
       System.out.println("Eres un niño ");
   }else if (edad <= 17){
       System.out.println("Eres un Adolecente");
   }else if (edad <= 59){
       System.out.println("Eres un Adulto ");
   }else 
        System.out.println("Eres un Adulto Mayor ");*/
   
   
/* 4. Calculadora de Descuento según categoría.
 Escribe un programa que solicite al usuario el precio de un producto y su categoría (A, B o C).
Luego, aplique los siguientes descuentos: 
Categoría A: 10% de descuento Categoría
 B: 15% de descuento Categoría
 C: 20% de descuento
 El programa debe mostrar el precio original, el descuento aplicado y el precio final

    Scanner calculadora = new Scanner(System.in);
    double precio; 
    System.out.println("Ingrese el precio del producto: ");
    precio= calculadora.nextDouble();
    
    if (precio <= 0){
        System.out.println("Precio invalido ");
    }
    
    String categoria;
    System.out.println("Ingrese la categoria (A, B, C)");
    categoria= calculadora.next().toUpperCase();
    
    double descuento = 0;
    
    switch(categoria){
        case "A":
            descuento= 0.10;
            break;
        case "B":
            descuento=0.15;
            break;
        case "C":
            descuento = 0.20;
            break;
       default:
           System.out.println("Categoria Invalida, no se aplica descuento. ");
    
    }
    
    double descuentoAplicado = precio * descuento;
    double precioFinal = precio - descuentoAplicado;
    
    
    System.out.println("\n--- RESUMEN DE COMPRA ---");
    System.out.println("Precio original: " + precio);
    System.out.println("Descuento aplicado: " + descuentoAplicado);
    System.out.println("El precio final es: " + precioFinal );*/

/*5.Escribe un programa que solicite números al usuario y sume solo los 
números pares. El ciclo debe continuar hasta que el usuario ingrese el número 
0, momento en el que se debe mostrar la suma total de los pares ingresados. 

   Scanner sc = new Scanner(System.in);
   
   int num = -1, sumaPar = 0;
   
   while(num!= 0){
   System.out.println("Ingrese números. Ingrese el 0 para terminar");    
   num = sc.nextInt();
   if (num % 2 == 0 && num != 0){
       sumaPar += num;
    }
   
   }
   System.out.println("La suma total de pares es de: " + sumaPar);*/

/*6. Contador de Positivos, Negativos y Ceros (for).  
Escribe un programa que pida al usuario ingresar 10 números enteros y 
cuente cuántos son positivos, negativos y cuántos son ceros. 


   Scanner contador = new Scanner(System.in);
   int numero;
   int numPos = 0;  
   int numNeg = 0;
   int numCe = 0;
   
   for(int i= 1; i <= 10; i++  ){
       System.out.println("Ingrese el número: ");
       numero = contador.nextInt();
       if (numero > 0){
           numPos++;
       } else if (numero < 0){
           numNeg++;
       } else {
           numCe++;
       }
   }
   
    System.out.println("El total de números positivos es: " + numPos);
    System.out.println("El total de número negativos es: " + numNeg);
    System.out.println("El total de ceros es: " + numCe);*/


/*7. Validación de Nota entre 0 y 10 (do-while). 
Escribe un programa que solicite al usuario una nota entre 0 y 10. Si el 
usuario ingresa un número fuera de este rango, debe seguir pidiéndole la nota 
hasta que ingrese un valor válido. 


  Scanner input = new Scanner(System.in);
  int nota;
  
  do{
      System.out.println("Ingrese una nota entre 0 y 10: ");
      nota = input.nextInt();
      if(nota < 0 || nota > 10 ){
          System.out.println("Nota invalida");
      }
  } while(nota < 0 || nota > 10);
  
  System.out.println("Nota valida: " + nota);*/


/*8. Cálculo del Precio Final con impuesto y descuento.  
Crea un método calcularPrecioFinal(double impuesto, double 
descuento) que calcule el precio final de un producto en un e-commerce. La 
fórmula es: 
PrecioFinal = PrecioBase + (PrecioBase×Impuesto) − (PrecioBase×Descuento) 
PrecioFinal = PrecioBase + (PrecioBase \times Impuesto) - (PrecioBase \times 
Descuento) 
Desde main(), solicita el precio base del producto, el porcentaje de 
impuesto y el porcentaje de descuento, llama al método y muestra el precio 
final. 


  Scanner calculo = new Scanner(System.in);
  
  double precioBase, impuestoPorcentaje, descuentoPorcentaje;
        
  System.out.println("Ingrese el precio del producto");
  precioBase = calculo.nextDouble();
  
  if(precioBase <= 0){
      System.out.println("El precio ingresado es invalido");
  }
  
  System.out.println("Ingrese el porcentaje de impuesto(Ej: 10 para 10%): ");
  impuestoPorcentaje = calculo.nextDouble();
  
  System.out.println("Ingrese el porcentaje del descuento(Ej: 10 para 10%) : ");
  descuentoPorcentaje = calculo.nextDouble();
  
  //Convertir porcentaje a decimales
  double impuesto = impuestoPorcentaje /100;
  double descuento = descuentoPorcentaje /100;    
  
  double precioFinal = calcularPrecioFinal(precioBase, impuesto, descuento);
  
  System.out.println("Precio base: " + precioBase);
  System.out.println("Impuesto aplicado: " + impuestoPorcentaje);
  System.out.println("Descuento aplicado: "+ descuentoPorcentaje);
  System.out.println("Precio final: " + precioFinal);*/

/* 9.  Composición de funciones para calcular costo de envío y total de compra. 
a. calcularCostoEnvio(double peso, String zona): Calcula el costo de 
envío basado en la zona de envío (Nacional o Internacional) y el peso del 
paquete. 
Nacional: $5 por kg  
Internacional: $10 por kg 
b. calcularTotalCompra(double precioProducto, double 
costoEnvio): Usa calcularCostoEnvio para sumar el costo del producto con 
el costo de envío. 
Desde main(), solicita el peso del paquete, la zona de envío y el precio 
del producto. Luego, muestra el total a pagar.
  
  Scanner funcion =  new Scanner(System.in);
  double precioProducto;
  System.out.println("Ingrese precio del producto: ");
  precioProducto = funcion.nextDouble();
  
  double peso;
  System.out.println("ingrese el peso del paquete en kg: ");
  peso= funcion.nextDouble();
  
  
  funcion.nextLine();
  
  String zona;
  System.out.println("Ingrese la zona de envío (Nacional/Internacional):");
  zona = funcion.nextLine();
  
  if (precioProducto > 0 && peso > 0) {
         double costoEnvio = calcularCostoEnvio(peso, zona);
         double totalCompra = calcularTotalCompra(precioProducto, costoEnvio);
         System.out.println("El costo del envio es: " + costoEnvio);
         System.out.println("Total de pagar es: " + totalCompra);
  
  }else {
      System.out.println("Datos inválidos. No se puede calcular el total. ");
  }*/
  
  
  /*10. Actualización de stock a partir de venta y recepción de productos. 
Crea un método actualizarStock(int stockActual, int cantidadVendida, 
int cantidadRecibida), que calcule el nuevo stock después de una venta y 
recepción 
de productos: 
NuevoStock = StockActual − CantidadVendida + CantidadRecibida 
NuevoStock = CantidadVendida + CantidadRecibida 
Desde main(), solicita al usuario el stock actual, la cantidad vendida y la 
cantidad recibida, y muestra el stock actualizado.
  
  
  Scanner stock = new Scanner(System.in);
  int stockActual, cantidadVendida, cantidadRecibida;
  System.out.println("Ingrese el stock actual del producto:");
  stockActual = stock.nextInt();
  System.out.println("Ingrese la cantidad vendida");
  cantidadVendida= stock.nextInt();
  System.out.println("Ingrese la cantidad recibida:");
  cantidadRecibida= stock.nextInt();
  
  int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
  System.out.println("\\nEl nuevo stock del producto es: " + nuevoStock);*/
  
  
  /*11. Cálculo de descuento especial usando variable global. 
Declara una variable global Ejemplo de entrada/salida: = 0.10. Luego, crea un 
método calcularDescuentoEspecial(double precio) que use la variable global para 
calcular el descuento especial del 10%. 
Dentro del método, declara una variable local descuentoAplicado, almacena 
el valor del descuento y muestra el precio final con descuento.
  
  Scanner descuentoE = new Scanner(System.in);
  double precio;
  System.out.println("Ingrese el precio del producto: ");
  precio= descuentoE.nextDouble();
  
  if (precio <= 0){
     System.out.println("El precio debe ser mayor a cero ");
  } else {
      calcularDescuentoEspecial(precio);
  }
  */
  
 /* Arrays y Recursividad:
 12. Modificación de un array de precios y visualización de resultados. Crea un programa que: 
a. Declare e inicialice un array con los precios de algunos productos.
 b. Muestre los valores originales de los precios. 
c. Modifique el precio de un producto específico. 
d. Muestre los valores modificados.
 
 double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99 };
 System.out.println(" PRECIOS ORIGINALES ");
 
 for(double precio : precios){
     System.out.println("Precio: " + precio);
 }
 
  precios[2] = 129.99; // Precio modificado
 
  System.out.println("Precios modificados:");
 
  for(double precio : precios){
     System.out.println("Precio: " + precio);
 }
 
 */
 
 /*13.  Impresión recursiva de arrays antes y después de modificar un elemento. 
Crea un programa que: 
a. Declare e inicialice un array con los precios de algunos productos. 
b. Use una función recursiva para mostrar los precios originales. 
c. Modifique el precio de un producto específico. 
d. Use otra función recursiva para mostrar los valores modificados. */
 
 double[] precios = {199.9, 299.5, 149.75, 399.0, 89.99};
 
 
  System.out.println("Precios originales:");
  imprimirPrecios(precios, 0);
 
  precios[2] = 129.99;
  
  System.out.println("Precios modificados:");
  imprimirPrecios(precios, 0);
  
  
  
  
 }
 

}


 

  
  
  
    

    
    
    
    

   
       
   
     
   
   
      

    
