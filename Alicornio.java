public class Alicornio extends Unicornio{

    private Integer magia;
    public Alicornio(String nombre, String color, Integer poder, Integer magia){
        super(nombre, color, poder);
        this.magia = magia;
    }

    @Override
    public void actuar(){
        if(magia > 1000){
            System.out.println(" Es un alicornio ");
        }else{
            System.out.println(" Es un pegaso ");
        }
    }
}