public class Estudiante extends Persona{
    protected int idEstudent;
    protected int cantCurses;
    protected double average;
    Estudiante() {
    //llama al constructor vacío de Persona
    super();
    }
    Estudiante(String name,int edad,int cedula,int idEstudent,int cantCurses, double average) {
        super(name,edad,cedula);//Inicializa la parte de Persona
        this.idEstudent = idEstudent;
        this.cantCurses =cantCurses;
        this.average = average;
    }
    //gets

    public double getAverage() {return average;}
    public int getCantCurses() {return cantCurses;}
    public int getIdEstudent() {return idEstudent;}
    //sets
    public void setAverage(double average) {this.average = average;}
    public void setCantCurses(int cantCurses) {this.cantCurses = cantCurses;}
    public void setIdEstudent(int idEstudent) {this.idEstudent = idEstudent;}
    @Override
    public String toString(){
        return "Nombre del estudiante: " + name+"\n"
                + "La edad del estudiante: " + edad +"\n"
                + "La cedula del estudiante es: " + cedula +"\n"
                + "El Id de estudiante es: "+ idEstudent + "\n"
                + "El promedio del estudiante es: "+average+"\n"
                + "La cantidad de cursos del estudinate es: "+ cantCurses+ "\n";
    }
}
