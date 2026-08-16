public class Persona {
    //atributos
    protected String name;
    protected int edad;
    protected int cedula;
    //constructores
    Persona(){ //por defecto
        name = "";
        edad = 0;
        cedula = 0;
    }
    Persona(String name,int edad,int cedula){
        this.name = name;
        this.edad = edad;
        this.cedula = cedula;
    }
    //gets
    String getName(){return name;}
    int getEdad(){return edad;}
    int getCedula(){return cedula;}
    //voids
    void setName(String name){this.name = name;}
    void setEdad(int edad){this.edad = edad;}
    void setCedula(int cedula){this.cedula = cedula;}
    //mostar información
    @Override
    public String toString() {
        return "Nombre del Persona: " + name+"\n"
                + "La edad del Persona: " + edad +"\n"
                + "La cedula del Persona es: " + cedula +"\n";
    }

}
