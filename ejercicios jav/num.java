public class num {

    public static void main(String[] args) {
        // creacion cadena vacia

        String n1 = "1,2,3,4,5,6,7,8,9,10";
        //se crea un arreglo con lo elementos de n1 separados

        String[] n2 = n1.split(",");
        //cadena de texto vacia
         String  Numbers ="";
         //mediante for se recorren los elementos de n2 y
         for(int i = 0; i < n2.length; i++) {

            //se añaen los numeros
            Numbers += n2[i];     
         }
       //impresion de elementos en numbers
                    
        System.out.println(Numbers);


       


    }
}
