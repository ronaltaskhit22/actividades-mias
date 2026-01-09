public class numbers  {
    //se crea el metodo main para efinor si un numero es p´rimo oh no
    public static void main(String[] args) {
        //se crean las varibles como  una inicial donde estara el numero
        int x = 8;
        //una de true or false  donde se die si  el numero llegara hacr primo oh no
        boolean result = true;
        //texto indicando qe si es primo
        String p = "primo";
        //texto indicando que no es primo
        String f = " no primo ";
        //si el numero enla variable es menoer a 2 se indiara qie no es posible de usar
        if (x <2) {
            System.out.println("Es es un numero  que no puede ser utilizado");
      }//en caso contrario 
      else {
 //se  recorrera el numero dispuesto en la variable si es un numero que no es divisible por si mismoo y el 1 
        for(int i = 2; i<x;  i++ ) {
      //si ese numero no deja residuo 
            if (x % i ==0) {
                //retorna false
             result = false;
    
            } break;
            // despues se rompe el ciclo y se pasa al else fuera del ciclo
            
            

        }
        //en caso de ser divisible por  uno o por el mismo numero se mostrara el siguiente mensaje
   if (result) {
    System.out.println("el numero es " + p);
    //si retorna false meduante el for mostrara este mensaje  con la variable f
   } else {
 System.out.println("el numero es " + f);
   }
      }
    }
}