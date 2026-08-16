package Interfaz;
import javax.swing.*;
import java.awt.*;

public class InterfazPrincipal extends JFrame {
    //Metodos para la intertfaz
    //Componentes
    private JTextField txtNombre,txtCedula, txtEdad;
    //Componentes privados Usuario
    private JButton btUsuario;

    //Botones
    private JButton btBuscar,btIngresar, btEliminar;

    //Contructor
    public InterfazPrincipal(){
        //Creacion de los Botones

        //Parte Ventana
        setTitle("Administrador de Personas"); //Ponerle un titulo
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //Cerrar la pantalla
        setSize(1200,600); //Tamano de la ventana
        setLocationRelativeTo(null);//La abre en el centro
        setLayout(new BorderLayout()); //Manejo de Layauds, sirve p[ara poner norte, sur etc...
        //Look and Feel
        lookandFeel();
        //Componentes
        initComponents();
        //Esto siempre debe de ir de ultimo
        setVisible(true); //Hacerla visible
        //setResizable(false); //No se puede redimencionar
    }
    //Configurar el Look and feel para igualar la visualiazacion del sistema nativo
    public void lookandFeel(){
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("No se puedo cargar Look and Feel");
        }
    }
    private void initComponents() {
        // Inicializan los botones
        btIngresar = new JButton("Ingresar");
        btEliminar = new JButton("Eliminar");
        btBuscar   = new JButton("Buscar");

        // Panel superior
        JPanel panelArriba = new JPanel(new BorderLayout());

// Panel central con los tres botones
        JPanel subPanelCentral = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        subPanelCentral.setBackground(Color.CYAN);
        subPanelCentral.add(btIngresar);
        subPanelCentral.add(btBuscar);
        subPanelCentral.add(btEliminar);

// Panel derecho con el botón de usuario
        JPanel subPanelEste = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        subPanelEste.setBackground(Color.CYAN);
        btUsuario = new JButton("Iniciar sesión");
        subPanelEste.add(btUsuario);

// Añadir los subpaneles al panel superior
        panelArriba.add(subPanelCentral, BorderLayout.CENTER);
        panelArriba.add(subPanelEste, BorderLayout.EAST);

        // Panel inferior
        JPanel panelAbajo = new JPanel();
        panelAbajo.setBackground(Color.LIGHT_GRAY);


        // Panel izquierdo
        JPanel panelIzquierda = new JPanel();
        panelIzquierda.setBackground(Color.ORANGE);

        // Panel derecho
        JPanel panelDerecha = new JPanel();
        panelDerecha.setBackground(Color.PINK);

        // Panel central
        JPanel panelCentro = new JPanel(new GridLayout(1,6,3,5));
        panelCentro.setBackground(Color.GREEN);
        txtNombre = new JTextField(15);
        txtCedula = new JTextField(15);
        txtEdad   = new JTextField(15);
        //panelCentro.add(new JLabel("Nombre:"));
      //  panelCentro.add(txtNombre);
        //panelCentro.add(new JLabel("Cédula:"));
       // panelCentro.add(txtCedula);
       // panelCentro.add(new JLabel("Edad:"));
       // panelCentro.add(txtEdad);
        //Dentro del panel central vamos a modificar el nombre
        JPanel filaNombre = new JPanel(new FlowLayout(FlowLayout.TRAILING));
        filaNombre.add(new JLabel("Nombre:"));
        filaNombre.add(new JTextField(10)); // ancho controlado
        panelCentro.add(filaNombre);
        JPanel filaCedula = new JPanel(new FlowLayout(FlowLayout.LEADING));
        filaCedula.add(new JLabel("Cedula"));
        filaCedula.add(new TextField(10));
        panelCentro.add(filaCedula);
        // Añadir paneles al frame con BorderLayout
        add(panelArriba, BorderLayout.NORTH);
        add(panelAbajo, BorderLayout.SOUTH);
        add(panelIzquierda, BorderLayout.WEST);
        add(panelDerecha, BorderLayout.EAST);
        add(panelCentro, BorderLayout.CENTER);
    }


    void main() {
        //SwingUtilities.invokeLater(InterfazPrincipal::new); //Se crean 2 ventanas (cuidado)
    }



}



