//se crea la clase arreglo
public class array {
    //se define el metodo main para crear y recorrer el arreglo
    public static void main(String[] args) {
    //se crea el arreglo vacio de nombre num
          int[] num ;
          //se da la distancia que toene ese arreglo
          num =  new int[5];
          //con un for se recorre la distwncia del arreglo desde la posicion 0 hastala 4 

        for(int i = 0; i < num.length; i++) {
//mientras se recorr el arreglo se multiplica el valor de cada posicion por 2 
            num[i] =i*2;
            //se imprime el arreglo  de numeros pares
  System.out.println(num[i]);
  }
}
}
