public class Pony extends Unicornio {
    private Integer inteligencia;

    public Pony(String nombre, String color, Integer poder, Integer inteligencia){
        super(nombre, color, poder);
        this.inteligencia = inteligencia;
    }

    @Override
    public void actuar(){
        if(inteligencia > 100){
            System.out.print(" Es un pony ");
        }else{
            System.out.print(" No es un pony ");
        }
    }
}
