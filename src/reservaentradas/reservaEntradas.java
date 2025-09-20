/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package reservaentradas;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author gaabb
 */
public class reservaEntradas {

 static boolean A1 = false,A2 = false,A3 = false,A4 = false,A5 = false,A6 = false;
     static boolean B1 = false,B2 = false,B3 = false,B4 = false,B5 = false,B6 = false;
     static boolean C1 = false,C2 = false,C3 = false,C4 = false,C5 = false,C6 = false;
     static boolean D1 = false,D2 = false,D3 = false,D4 = false,D5 = false,D6 = false;
     static boolean E1 = false,E2 = false,E3 = false,E4 = false,E5 = false,E6 = false;

    
     static String asientoReserva = null;
     static Timer reloj = null;
     static long tiempoReserva=0;
     
     
     
       public static void main(String[] args) {
            
            
           int edad =0 ,opcion;
           int totalPago =0;
           int precioGeneral = 35000;
           String ubicacion = ""; 
           String codigoAsiento ="";
          
           
            Scanner tc = new Scanner(System.in);

            while(true){
            //Se muestra el menu principal al usuario
 //BREAK PRUEBA OPCIONES MENU           
            System.out.println("===..::Menu de Compra::..===");
            System.out.println("1. Reservar Entrada.\n2. Modificar Entrada Reservada.\n3. Confirmar y Comprar Entrada.\n4. Imprimir Boleta.\n0.Salir.");
                opcion =tc.nextInt();
                 tc.nextLine(); //TOMA LA LINEA SIN DUPLICAR AL PULSAR ENTER // NO BORRAR O DUPLICA 1 OPCION
              //SI QUIERE COMPRAR ENTRADA MOSTRAR LUGARES DISPONIBLES

           //CONTROL DE INGRESO DE DATO VALIDO
           if (opcion < 0 || opcion > 4) {
             System.out.println("Opcion no Valida. Favor ingresa una opcion entre 0 y 4.");
             continue;
  //FIN BREAK OPCIONES MENU           
             }//FIN IF OPCIONES MENU

//INICIO BREAKPOINT PRUEBAS OPCION 1  
           if(opcion==1){
               //SI YA TIENE UNA RESERVA   
            if(asientoReserva!=null){
            System.out.println("Ya existe una reserva pendiente("+asientoReserva+"). debe Confirmarla");
              continue;
                  }

            System.out.println("===..::Selecciona tu asiento::..===");
            System.out.println("[ ] Disponible |[R] Reservado| [X] Ocupado ");

            System.out.println(" ");
              //CONTEO DE LOS ASIENTOS
              for (int i = 1; i <= 6; i++) {
             //PRINT IMPRIMIRA HACIA EL LADO
            
             System.out.print("   "+i+"");
             }
             //PRINTL FUERA DEL FOR PARA IMPRIMIR HACIA ABAJO
             System.out.println("");

            //SE MUESTRAN LOS ASIENTOS DISPONIBLES Y OCUPADOS
 //BREAKPOINT SE CONFIRMA QUE ASIENTOS SE IMPRIMEN DE MANERA CORRECTA (FILA Y COLUMNA)           
             System.out.println("A |"
                     + (A1 ? "[X]" :("A1".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (A2 ? "[X]" :("A2".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (A3 ? "[X]" :("A3".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (A4 ? "[X]" :("A4".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (A5 ? "[X]" :("A5".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (A6 ? "[X]" :("A6".equals(asientoReserva)? "[R]" :"[ ]"))+ "");
             System.out.println("B |"
                     + (B1 ? "[X]" :("B1".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (B2 ? "[X]" :("B2".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (B3 ? "[X]" :("B3".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (B4 ? "[X]" :("B4".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (B5 ? "[X]" :("B5".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (B6 ? "[X]" :("B6".equals(asientoReserva)? "[R]" :"[ ]"))+ "");
             System.out.println("C |"
                     + (C1 ? "[X]" :("C1".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (C2 ? "[X]" :("C2".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (C3 ? "[X]" :("C3".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (C4 ? "[X]" :("C4".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (C5 ? "[X]" :("C5".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (C6 ? "[X]" :("C6".equals(asientoReserva)? "[R]" :"[ ]"))+ "");
             System.out.println("D |"
                     + (D1 ? "[X]" :("D1".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (D2 ? "[X]" :("D2".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (D3 ? "[X]" :("D3".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (D4 ? "[X]" :("D4".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (D5 ? "[X]" :("D5".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (D6 ? "[X]" :("D6".equals(asientoReserva)? "[R]" :"[ ]"))+ "");
             System.out.println("E |"
                     + (E1 ? "[X]" :("E1".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (E2 ? "[X]" :("E2".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (E3 ? "[X]" :("E3".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (E4 ? "[X]" :("E4".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (E5 ? "[X]" :("E5".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (E6 ? "[X]" :("A6".equals(asientoReserva)? "[R]" :"[ ]"))+ "");
//FIN PRUEBA DE IMPRESION VISUAL PARA USUARIO

                 System.out.println("");
                 System.out.println("Elige tu asiento:");
                         
                //AL INGRESAR EL ASIENTO ELIMINA LOS ESPACIOS Y CAMBIA LAS LETRAS A MAYUSCULAS
                 codigoAsiento = tc.nextLine().trim().toUpperCase();
                 
 //BREAKPOINT DE VALIDACION DE ASIENTO  
  //SI EL LARGO DEL CODIGO DE ASIENTO ES MAYOR A 2 DIGITOS
                  if (codigoAsiento.length ( ) < 2) {
                    System.out.println("Codigo Invalido");
                      continue;
                      }
                  //SI NO INGRESA NADA 
                  if(codigoAsiento.isEmpty()){
                      System.out.println("No has registrado nada. Favor indica un asiento");
                      continue;
                  }
                  
              
                  char fila = codigoAsiento.charAt(0);//SE QUITA EL CARACTER VINCULADO A 0
                      String numTxt =codigoAsiento.substring(1); 
                     int numero;
                  
                    //CONTROL DE EXCEPCIONES
                     try{  
                     //TRANSFORMAMOS EL DATO TXT A NUMERO
                      numero =Integer.parseInt(numTxt); //CONFIRMA QUE NO SEAN 2 LETRAS
                       }
                   //EXCEPCION AL ERROR DE CAIDA AL TENER 2 LETRAS O CARACTERES INVALIDOS
                     catch(NumberFormatException e){
                    System.out.println(" Numero de asiento invalido");   
                       continue;
                         }                     
                   //SI INGRESA FILA O COLUMNAS NO REGISTRADAS
                    if(fila < 'A' || fila >'E' || numero <1 || numero >6 ){
                     System.out.println("Asiento fuera del rango");
                     System.out.println("(Fila A- E, Columnas 1-6)");
                     continue;
                          } 
            
 //FIN BREAKPOINT PRUEBA DE VALIDAR ASIENTO        
                    
                    //FILA LETRAS
                    //COLUMNA NUMERO 
                    
                  boolean ocupado = false;
                   //OCUPADO INICIA EN FALSO PARA MOSTRAR LOS ASIENTOS DISPONIBLES
                     if (fila =='A'){
                      if(numero == 1 ) ocupado= A1;
                        else  if(numero == 2 ) ocupado= A2;
                        else if(numero == 3 ) ocupado= A3;
                        else if(numero == 4) ocupado= A4;
                        else if(numero == 5 ) ocupado= A5;
                        else ocupado =A6;
                            }
                      if (fila =='B'){
                       if(numero == 1 ) ocupado= B1;
                         else  if(numero == 2 ) ocupado= B2;
                         else if(numero == 3 ) ocupado= B3;
                         else if(numero == 4) ocupado= B4;
                         else if(numero == 5 ) ocupado= B5;
                         else ocupado =B6;
                           }
                      if (fila =='C'){
                       if(numero == 1 ) ocupado= C1;
                          else  if(numero == 2 ) ocupado= C2;
                          else if(numero == 3 ) ocupado= C3;
                          else if(numero == 4) ocupado= C4;
                          else if(numero == 5 ) ocupado= C5;
                          else ocupado =C6;
                           }
                      if (fila =='D'){
                       if(numero == 1 ) ocupado= D1;
                          else  if(numero == 2 ) ocupado= D2;
                          else if(numero == 3 ) ocupado= D3;
                          else if(numero == 4) ocupado= D4;
                          else if(numero == 5 ) ocupado= D5;
                          else ocupado =D6;
                           }
                      if (fila =='E'){
                       if(numero == 1 ) ocupado= E1;
                          else  if(numero == 2 ) ocupado= E2;
                          else if(numero == 3 ) ocupado= E3;
                          else if(numero == 4) ocupado= E4;
                          else if(numero == 5 ) ocupado= E5;
                          else ocupado =E6;
                           }
                  //SI SELECCIONA UN ASIENTO RESERVADO.
                  
  //BREAKPOINT VALIDACION DE ASIENTO RESERVADO Y TIEMPO DE RESERVA                
              if(codigoAsiento.equals(asientoReserva)){
                System.out.println("[R] Asiento Reservado Temporalmente.");
                 continue;
                    }           
              if(ocupado){ //MENSAJE SI ASIENTO ESTA OCUPADO
                System.out.println("[X] Asiento se encuentra ocupado.Selecciona otro");
                 continue;
                    }      
                asientoReserva = codigoAsiento;
                tiempoReserva = System.currentTimeMillis()+5*60*1000; // MINUTOS X SEGUDOS DE 1 MIN X 1000
             
               try{
                 if(reloj!=null){reloj.cancel();}   
                 }catch(Exception e){
                 System.out.println("Aviso.Reiniciando temporizador...");
                 }
               
               reloj = new Timer(true);
               
               
               reloj.schedule(new TimerTask(){
                @Override   
              public void run(){   
               if(asientoReserva !=null && System.currentTimeMillis()>= tiempoReserva){
                System.out.println("***TIEMPO AGOTADO: La reserva de "+asientoReserva+" expiro");
                asientoReserva=null;
                tiempoReserva=0;     
                    }    
                 }
               }, 5*60*1000);
 //FIN BREAKPOINT VALIDACION ASIENTO          
            System.out.println("Asiento "+codigoAsiento+" reservado Temporalmente");
            System.out.println("Tienes 5 min para confirmar y comprar tu entrada.(Opcion 3 en el menu)");
 //FIN BREAKPOINT PRUEBAS OPCION 1          
           }// FIN OPCION 1
               
//INICIO BREAKPOINT OPCION 2          
             else if(opcion == 2) {
                if(asientoReserva==null){
                 System.out.println("No hay entrada reservada");
                 continue;  
                 }
                System.out.println("Tu asiento reservado es "+asientoReserva); 
                System.out.println("Quieres modificarlo?(S/N)");
                String respuesta = tc.nextLine().trim().toUpperCase();
               
            if(!respuesta.equals("S")){
                System.out.println("Modificación Cancelada.");
                continue;
            }    
            
          System.out.println("===..::Selecciona tu asiento::..===");
          System.out.println("[ ] Disponible |[R] Reservado| [X] Ocupado ");

            System.out.println(" ");
              //CONTEO DE LOS ASIENTOS
              for (int i = 1; i <= 6; i++) {
             //PRINT IMPRIMIRA HACIA EL LADO
            
             System.out.print("  "+i+" ");
             }
             //PRINTL FUERA DEL FOR PARA IMPRIMIR HACIA ABAJO
             System.out.println("");

            //SE MUESTRAN LOS ASIENTOS PARA MODIFICAR
             System.out.println("A |"
                     + (A1 ? "[X]" :("A1".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (A2 ? "[X]" :("A2".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (A3 ? "[X]" :("A3".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (A4 ? "[X]" :("A4".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (A5 ? "[X]" :("A5".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (A6 ? "[X]" :("A6".equals(asientoReserva)? "[R]" :"[ ]"))+ "");
             System.out.println("B |"
                     + (B1 ? "[X]" :("B1".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (B2 ? "[X]" :("B2".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (B3 ? "[X]" :("B3".equals(asientoReserva)? "[R]" :"[ ]"))+ ""  
                     + (B4 ? "[X]" :("B4".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (B5 ? "[X]" :("B5".equals(asientoReserva)? "[R]" :"[ ]"))+ ""
                     + (B6 ? "[X]" :("B6".equals(asientoReserva)? "[R]" :"[ ]"))+ "");
             System.out.println("C |"
                     + (C1 ? "[X]" :("C1".equals(asientoReserva)? "[R]" :"[  ]"))+ ""
                     + (C2 ? "[X]" :("C2".equals(asientoReserva)? "[R]" :"[  ]"))+ ""  
                     + (C3 ? "[X]" :("C3".equals(asientoReserva)? "[R]" :"[  ]"))+ ""  
                     + (C4 ? "[X]" :("C4".equals(asientoReserva)? "[R]" :"[  ]"))+ ""
                     + (C5 ? "[X]" :("C5".equals(asientoReserva)? "[R]" :"[  ]"))+ ""
                     + (C6 ? "[X]" :("C6".equals(asientoReserva)? "[R]" :"[  ]"))+ "");
             System.out.println("D |"
                     + (D1 ? "[X]" :("D1".equals(asientoReserva)? "[R]" :"[  ]"))+ ""
                     + (D2 ? "[X]" :("D2".equals(asientoReserva)? "[R]" :"[  ]"))+ ""  
                     + (D3 ? "[X]" :("D3".equals(asientoReserva)? "[R]" :"[  ]"))+ ""  
                     + (D4 ? "[X]" :("D4".equals(asientoReserva)? "[R]" :"[  ]"))+ ""
                     + (D5 ? "[X]" :("D5".equals(asientoReserva)? "[R]" :"[  ]"))+ ""
                     + (D6 ? "[X]" :("D6".equals(asientoReserva)? "[R]" :"[  ]"))+ "");
             System.out.println("E |"
                     + (E1 ? "[X]" :("E1".equals(asientoReserva)? "[R ]" :"[  ]"))+ ""
                     + (E2 ? "[X]" :("E2".equals(asientoReserva)? "[R ]" :"[  ]"))+ ""  
                     + (E3 ? "[X]" :("E3".equals(asientoReserva)? "[R ]" :"[  ]"))+ ""  
                     + (E4 ? "[X]" :("E4".equals(asientoReserva)? "[R ]" :"[  ]"))+ ""
                     + (E5 ? "[X]" :("E5".equals(asientoReserva)? "[R ]" :"[  ]"))+ ""
                     + (E6 ? "[X]" :("A6".equals(asientoReserva)? "[R ]" :"[  ]"))+ "");   
            
                 System.out.println("");
                 System.out.println("Elige tu nuevo asiento:");
               String nuevoAsiento = tc.nextLine().trim().toUpperCase();
                    
               
              //SI EL LARGO DEL CODIGO DE ASIENTO ES MAYOR A 2 DIGITOS
                   if (nuevoAsiento.length ( ) < 2) {
                     System.out.println("Codigo Invalido");
                       continue;
                         }
                  if(nuevoAsiento.isEmpty()){
                      System.out.println("No has registrado nada. Favor indica un asiento");
                      continue;
                  }
                   
               char fila = nuevoAsiento.charAt(0);//SE QUITA EL CARACTER VINCULADO A 0
                String numTxt = nuevoAsiento.substring(1); 
                 int numero;
                  
                  //CONTROL DE EXCEPCIONES
                  try{  
                  //TRANSFORMAMOS EL DATO TXT A NUMERO
                   numero =Integer.parseInt(numTxt); //CONFIRMA QUE NO SEAN 2 LETRAS
                   }
                  //EXCEPCION AL ERROR DE CAIDA AL TENER 2 LETRAS O CARACTERES INVALIDOS
                   catch(NumberFormatException e){
                   System.out.println(" Numero de asiento invalido");   
                    continue;
                     }
                //SI INGRESA FILA O COLUMNAS NO REGISTRADAS
                  if(fila < 'A' || fila >'E' || numero <1 || numero >6 ){
                   System.out.println("Asiento fuera del rango");
                   System.out.println("(Fila A- E, Columnas 1-6)");
                   continue;
                          }
               
                  boolean ocupado = false;
                   //OCUPADO INICIA EN FALSO PARA MOSTRAR LOS ASIENTOS DISPONIBLES
                     if (fila =='A'){
                      if(numero == 1 ) ocupado= A1;
                        else  if(numero == 2 ) ocupado= A2;
                        else if(numero == 3 ) ocupado= A3;
                        else if(numero == 4) ocupado= A4;
                        else if(numero == 5 ) ocupado= A5;
                        else ocupado =A6;
                            }
                      if (fila =='B'){
                       if(numero == 1 ) ocupado= B1;
                         else  if(numero == 2 ) ocupado= B2;
                         else if(numero == 3 ) ocupado= B3;
                         else if(numero == 4) ocupado= B4;
                         else if(numero == 5 ) ocupado= B5;
                         else ocupado =B6;
                           }
                      if (fila =='C'){
                       if(numero == 1 ) ocupado= C1;
                          else  if(numero == 2 ) ocupado= C2;
                          else if(numero == 3 ) ocupado= C3;
                          else if(numero == 4) ocupado= C4;
                          else if(numero == 5 ) ocupado= C5;
                          else ocupado =C6;
                           }
                      if (fila =='D'){
                       if(numero == 1 ) ocupado= D1;
                          else  if(numero == 2 ) ocupado= D2;
                          else if(numero == 3 ) ocupado= D3;
                          else if(numero == 4) ocupado= D4;
                          else if(numero == 5 ) ocupado= D5;
                          else ocupado =D6;
                           }
                      if (fila =='E'){
                       if(numero == 1 ) ocupado= E1;
                          else  if(numero == 2 ) ocupado= E2;
                          else if(numero == 3 ) ocupado= E3;
                          else if(numero == 4) ocupado= E4;
                          else if(numero == 5 ) ocupado= E5;
                          else ocupado =E6;
                           }
                  //SI SELECCIONA UN ASIENTO RESERVADO.             
              if(nuevoAsiento.equals(asientoReserva)){
                System.out.println("El asiento indicado es el mismo que tienes.");
                 continue;
                    }           
              if(ocupado){ //MENSAJE SI ASIENTO ESTA OCUPADO
                System.out.println("[X] Asiento "+nuevoAsiento+" se encuentra ocupado.Selecciona otro");
                 continue;
                    }   
              asientoReserva=nuevoAsiento;
               System.out.println("Tu reserva se ha modificado con exito.");
 //FIN BREAKPOINT OPCION2                  
            } //FIN DE LA OPCION 2
                 
//INICIO BREAKPOINT OPCION 3           
               else if (opcion ==3){
                   //NO HAY RESERVAS INGRESADAS
                 if (asientoReserva==null){
                  System.out.println("No hay reservas pendientes para confirmar.");
                  continue;
                 } 
                 //SE EXPIRA EL TIEMPO DE RESERVA
                 if(System.currentTimeMillis()> tiempoReserva ){
                     System.out.println("Tu reserva a expirado. Debes volver a reservar.");
                     
                     
                   //SE LIBERA EL ASIENTO Y EL TEMPORIZADOR
                     asientoReserva=null;
                     tiempoReserva=0;
                     //TEMPORIZADOR
                    try{
                     if(reloj!=null){reloj.cancel();}   
                        }catch(Exception e){}   
                    reloj=null; 
                    continue;
                       }  
                 //CONFIRMAR RESERVA
               System.out.println("Confirmar Reserva?(S/N)");
               String confReserva = tc.nextLine().trim().toUpperCase();
               
                if(!confReserva.equals("S")){
                    System.out.println("Reserva Cancelada");
                        asientoReserva=null;
                         tiempoReserva=0;
                     //TEMPORIZADOR
                    try{
                     if(reloj!=null){reloj.cancel();}   
                        }catch(Exception e){}   
                    reloj=null; 
                    continue;
                       }
                
            char fila = asientoReserva.charAt(0);//SE QUITA EL CARACTER VINCULADO A 0
           int numero = Integer.parseInt(asientoReserva.substring(1)); 
             
  // SE VERIFICAN LOS ASIENTOS A CONFIRMAR Y COMPRAR
                if (fila =='A'){
                   if(numero == 1 ) A1 = true;
                        else  if(numero == 2 ) A2 = true;
                        else if(numero == 3 ) A3 = true;
                        else if(numero == 4) A4 = true;
                        else if(numero == 5 )A5 = true;
                        else A6 = true;
                       }
                if (fila =='B'){
                   if(numero == 1 ) B1 = true;
                        else  if(numero == 2 ) B2 = true;
                        else if(numero == 3 ) B3 = true;
                        else if(numero == 4) B4 = true;
                        else if(numero == 5 )B5 = true;
                        else B6 = true;
                         }
                if (fila =='C'){
                   if(numero == 1 ) C1 = true;
                        else  if(numero == 2 ) C2 = true;
                        else if(numero == 3 ) C3 = true;
                        else if(numero == 4) C4 = true;
                        else if(numero == 5 )C5 = true;
                        else C6 = true;
                         }
                 if (fila =='D'){
                   if (numero == 1 ) D1 = true;
                        else if(numero == 2 ) D2 = true;
                        else if(numero == 3 ) D3 = true;
                        else if(numero == 4) D4 = true;
                        else if(numero == 5 )D5 = true;
                        else D6 = true;
                           }
                 if (fila =='E'){
                   if(numero == 1 ) E1 = true;
                        else  if(numero == 2 ) E2 = true;
                        else if(numero == 3 ) E3 = true;
                        else if(numero == 4) E4 = true;
                        else if(numero == 5 )E5 = true;
                        else E6 = true;
                            }
 //BREAKPOINT PRUEBA CONFIRMAR EDAD Y APLICAR DCTO //                
               System.out.print("Ingresa tu edad: ");
                edad = tc.nextInt();
                  tc.nextLine(); 
                                         
               //VALIDACION DE EDAD CORRECTA
                while (edad <= 0 || edad > 100) {
                 System.out.println("Edad inválida. Ingresa una edad entre 1 y 100:");
                  edad = tc.nextInt();
                  tc.nextLine();
                    } //FIN WHILE 
  
                
                
                    precioGeneral = 35000;
               int totalSinDescuento = precioGeneral;
                int descuento = 0;

                if (edad <= 18) {
                 descuento = (totalSinDescuento * 10) / 100;
                  } else if (edad >= 60) {
                 descuento = (totalSinDescuento * 15) / 100;
                    }

                totalPago = totalSinDescuento - descuento;         
                 
                  asientoReserva=null;
                  tiempoReserva=0;
                     //TEMPORIZADOR
                    try{
                     if(reloj!=null){reloj.cancel();}   
                        }catch(Exception e){}   
                        reloj=null;
 //FIN BREAK EDAD Y CALCULO DCTO//FUNCIONA                   
             System.out.println("Reserva Confirmada "+codigoAsiento+" Precio $:"+totalPago);
                codigoAsiento=null;
                tiempoReserva=0;
                System.out.println("");
     //FIN BREAKPOINT OPCION3               
                 }//FIN DE LA OPCION 3
    
               
 //526 BREAKPOINT PRUEBA OPCION4              
             else if(opcion==4){
                 System.out.println("");
                 System.out.println("===..::Boleta de Reserva::..===");
                 int subtotal=0;
                 
                 
                if(A1){System.out.println("Asiento A1 - Precio $"+totalPago);subtotal+=totalPago;}
                if(A2){System.out.println("Asiento A2 - Precio $"+totalPago);subtotal+=totalPago;}
                if(A3){System.out.println("Asiento A3 - Precio $"+totalPago);subtotal+=totalPago;}
                if(A4){System.out.println("Asiento A4 - Precio $"+totalPago);subtotal+=totalPago;}
                if(A5){System.out.println("Asiento A5 - Precio $"+totalPago);subtotal+=totalPago;}
                if(A6){System.out.println("Asiento A6 - Precio $"+totalPago);subtotal+=totalPago;}
                
                if(B1){System.out.println("Asiento B1 - Precio $"+totalPago);subtotal+=totalPago;}
                if(B2){System.out.println("Asiento B2 - Precio $"+totalPago);subtotal+=totalPago;}
                if(B3){System.out.println("Asiento B3 - Precio $"+totalPago);subtotal+=totalPago;}
                if(B4){System.out.println("Asiento B4 - Precio $"+totalPago);subtotal+=totalPago;}
                if(B5){System.out.println("Asiento B5 - Precio $"+totalPago);subtotal+=totalPago;}
                if(B6){System.out.println("Asiento B6 - Precio $"+totalPago);subtotal+=totalPago;}
                
                if(C1){System.out.println("Asiento C1 - Precio $"+totalPago);subtotal+=totalPago;}
                if(C2){System.out.println("Asiento C2 - Precio $"+totalPago);subtotal+=totalPago;}
                if(C3){System.out.println("Asiento C3 - Precio $"+totalPago);subtotal+=totalPago;}
                if(C4){System.out.println("Asiento C4 - Precio $"+totalPago);subtotal+=totalPago;}
                if(C5){System.out.println("Asiento C5 - Precio $"+totalPago);subtotal+=totalPago;}
                if(C6){System.out.println("Asiento C6 - Precio $"+totalPago);subtotal+=totalPago;}
                
                if(D1){System.out.println("Asiento D1 - Precio $"+totalPago);subtotal+=totalPago;}
                if(D2){System.out.println("Asiento D2 - Precio $"+totalPago);subtotal+=totalPago;}
                if(D3){System.out.println("Asiento D3 - Precio $"+totalPago);subtotal+=totalPago;}
                if(D4){System.out.println("Asiento D4 - Precio $"+totalPago);subtotal+=totalPago;}
                if(D5){System.out.println("Asiento D5 - Precio $"+totalPago);subtotal+=totalPago;}
                if(D6){System.out.println("Asiento D6 - Precio $"+totalPago);subtotal+=totalPago;}
                
                if(E1){System.out.println("Asiento E1 - Precio $"+totalPago);subtotal+=totalPago;}
                if(E2){System.out.println("Asiento E2 - Precio $"+totalPago);subtotal+=totalPago;}
                if(E3){System.out.println("Asiento E3 - Precio $"+totalPago);subtotal+=totalPago;}
                if(E4){System.out.println("Asiento E4 - Precio $"+totalPago);subtotal+=totalPago;}
                if(E5){System.out.println("Asiento E5 - Precio $"+totalPago);subtotal+=totalPago;}                if(E6){System.out.println("Asiento E6 - Precio $"+totalPago);subtotal+=totalPago;}
//FIN DEL BREAKPOINT OPCION 4                
       
             }//FIN OPCION 4
             else{
               System.out.println("Saliendo del sistema.Gracias por usar el programa");
               break;
             }
           
            }//FIN DEL WHILE.
          
            tc.close();
           
        }
}

       
        
             
             



            

      
                     


          