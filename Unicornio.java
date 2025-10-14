public class Unicornio {
    private String nombre;
    private String color;
    private Integer poder;

    public Unicornio(String nombre, String color, Integer poder){
        this.nombre = nombre;
        this.color = color;
        this.poder = poder;
    }

    public Integer getPoder() {
        return poder;
    }

    public void setPoder(Integer poder) {
        this.poder = poder;
    }

    public void actuar(){
        System.out.print(" El unicornio se llama: " + nombre + " su color es: " + color + " y su poder es: " + poder);
    }
}
