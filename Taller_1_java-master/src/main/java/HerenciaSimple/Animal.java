/**
 * Herencia Simple
 */
package HerenciaSimple;


public class Animal {
    private String nombre;
    private int edad;
    private String raza;

    public Animal(String nombre, int edad, String raza) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }
    
    public String respirar(){
        return (nombre + " esta respirando");
    }
    
    static void nomRaza(String txtnom, String txtraza)
    {
        System.out.println(txtnom+" es de raza "+txtraza);

    }
    
    private void emitirSonido(String txtnomb ){
        System.out.println(txtnomb + " esta ladrando");
    }
    
    
    
// metodo de arranque

    public static void main(String[] args) {
        
        Animal miAnimal = new Animal("Chandita",12, "Cacri");
        System.out.println(miAnimal.nombre);
        nomRaza("Chandita","Cacri");
        System.out.println(miAnimal);
        
        
    }
    
    
    
    
    
}
