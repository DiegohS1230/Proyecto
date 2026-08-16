public class Trabajador extends Persona{
    //atributos
    private String puesto;
    private double sueldo;
    //constructor
    Trabajador(){
        super();
        this.puesto = "";
        this.sueldo = 0f;
    }
    Trabajador(String name,int edad,int cedula,String puesto,double sueldo){
        super(name, edad, cedula);
        this.puesto = puesto;
        this.sueldo = sueldo;
    }

    public String getPuesto() {return puesto;}
    public void setPuesto(String puesto) {this.puesto = puesto;}

    public double getSueldo() {return sueldo;}
    public void setSueldo(double sueldo) {this.sueldo = sueldo;}
    @Override
    final public String toString(){
        return "Nombre del Trabajador: " + name+"\n"
                + "La edad del Trabajador: " + edad +"\n"
                + "La cedula del Trabajador : " + cedula +"\n"
                + "El puesto del Trabajador: " + puesto +"\n"
                + "El sueldo del trabajador: "+ sueldo + "\n";


    }
}
