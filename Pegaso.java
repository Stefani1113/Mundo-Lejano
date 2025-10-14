public class Pegaso extends Unicornio {
    private Integer fuerza;

    public Pegaso(String nombre, String color, Integer poder, Integer fuerza){
        super(nombre, color, poder);
        this.fuerza = fuerza;
    }

    @Override
    public void actuar(){
        if(fuerza > 100){
            System.out.println(" Es un pegaso ");
        }else{
            System.out.println(" Es un pony ");
        }
    }
}
