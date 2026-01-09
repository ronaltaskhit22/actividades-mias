
public class EmpleadoMedioTiempo extends Empleado {
    private double horastrabajadas;
    private double valorhora;

 
public EmpleadoMedioTiempo(String name, double horastrabajadas, double valorhora) {
  super(name);
  this.horastrabajadas = horastrabajadas;
  this.valorhora = valorhora;

}


@override
public double calularsalary() {
return horastrabajadas *valorhora;
}




public class main {
    public static  void main(String[] args) {
        EmpleadoMedioTiempo[]arrempleado = new EmpleadoMedioTiempo [arrempleado];

       
    }
}
}
