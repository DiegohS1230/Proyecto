import java.util.ArrayList;

public class ColeccionPesona {
    protected ArrayList<Persona> lista;//creo uno como atributo
    //metodos normales
    //constructor
    ColeccionPesona(){lista = new ArrayList<>();}
    //metodos accceso
    public ArrayList<Persona> getLista() {return lista;}
    public void setLista(ArrayList<Persona> lista) {this.lista = lista;}
    public boolean agregarPersona(Persona p1){return lista.add(p1);}
    public boolean EliminarPersona(Persona p1){return lista.remove(p1);}
    public String BuscarPersonaNombre(String p1){
        if(p1.isEmpty()) return "Búsqueda de persona vacía";
        for (Persona personas : lista){if(personas.getName().equalsIgnoreCase(p1)){return personas.getName();}}
        return "Persona no encontrada";
    }
    //toString
    @Override
    final public String toString(){
        StringBuilder resultado = new StringBuilder();
        for(Persona personas : lista){resultado.append(personas.toString()).append("\n");}
    return resultado.toString();
    }









}
