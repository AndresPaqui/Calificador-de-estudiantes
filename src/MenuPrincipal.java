import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {
    private CardLayout navegador; //El barajador
    private JPanel contenedorPrincipal; //El mazo de cartas

    public MenuPrincipal () {
        //Configuracion academica
        setTitle("Sitema academico");
        setSize(700, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        //1.- Logica y paneles
        Sistema sis = new Sistema(); //Logica compartida del programa

        //Instanciamos el panel de mostrar notas

        MostrarNotasPanel panelNotas = new MostrarNotasPanel();

        //Instanciamos el panel de agregar estudiante
        AgregarEstudiantePanel panelAgrEstudiante = new AgregarEstudiantePanel(sis, panelNotas);

        //2.- Contenedor de los paneles (Cartas el mazo)
        navegador = new CardLayout();
        contenedorPrincipal = new JPanel(navegador);

        //Registrar los paneles dandoles un ID (nombre de texto)
        contenedorPrincipal.add(panelAgrEstudiante, "PANTALLA_AGREGAR");
        contenedorPrincipal.add(panelNotas, "PANTALLA_NOTAS");

        //3. Menu de navegacion
        JPanel menuMenu = new JPanel();
        JButton btnAgrEstudiante = new JButton("Resgistrar Estudiante");
        JButton btbVerNotas = new JButton("Ver notas");

        menuMenu.add(btnAgrEstudiante);
        menuMenu.add(btbVerNotas);

        //4. Acciones (Asignar acciones a cada boton)
        //Le pedimos al navegador que muestre la pantalla "carta" por su nombre
        btnAgrEstudiante.addActionListener(e -> navegador.show(contenedorPrincipal, "PANTALLA_AGREGAR"));
        btbVerNotas.addActionListener(e -> navegador.show(contenedorPrincipal, "PANTALLA_NOTAS"));

        //Amado final
        add(menuMenu, BorderLayout.NORTH);
        add(contenedorPrincipal, BorderLayout.CENTER);

        setLocationRelativeTo(null);

        //Mostrar la ventana
        setVisible(true);

    }
}
