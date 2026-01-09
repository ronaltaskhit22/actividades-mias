//se crea el metodo para guardar un navi medinte interface
interface Name {
  void newnav(String name) ;
}

//se crea la clae omatikaya una deoendencia

class omatikaya implements Name{
    @Override
    public void newnav(String name) {
//se imprime valor  ombre
        System.out.println(name);
    }
}
//se crea la clase principal

public class navi  {
  private final Name name;
//se crea el constructor
  public navi(Name name) {
    this.name = name;

  }

//se da el nombre del na'vi mediante el metodo main y digioendo los pasos a 
// continuacion
  public static void main(String[] args) {
    //se usa un nuevo objeto donde estaran los nombres
    omatikaya miomatkaya = new omatikaya();
    //se guarda valor en ese objeto 
    miomatkaya.newnav("tuk");
  }
}


