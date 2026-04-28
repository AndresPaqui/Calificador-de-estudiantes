import javax.swing.*;
import java.awt.*;

public class MostrarNotasPanel  extends JPanel{
    private JTextArea areaNotas;

    public MostrarNotasPanel() {
        setLayout(new BorderLayout());

        // Sub panel para titulo y encabezados
        JPanel panelSuperior = new JPanel(new GridLayout(2,1));

        JLabel titulo = new JLabel("NOTAS DE LOS ESTUDIANTES",SwingConstants.CENTER);
        JLabel encabezado =  new JLabel(String.format("%-20s | %-10s | %-10s | %-10s | %-10s | %-10s", "Nombre", "Nota1", "Nota2", "Nota3", "Promedio", "Estado"));
        encabezado.setFont(new Font("Monospaced", Font.BOLD, 14));

        //Colocamos el sub panel arriba
        panelSuperior.add(titulo);
        panelSuperior.add(encabezado);
        add(panelSuperior, BorderLayout.NORTH);

        areaNotas = new JTextArea();
        areaNotas.setEditable(false);
        areaNotas.setFont(new Font("Monospaced", Font.BOLD, 14));

        add(new JScrollPane(areaNotas), BorderLayout.CENTER);

    }

    //Metodo para aparecer las notas en este panel

    public void agregarEstudiantePanel(String texto) {
        areaNotas.append(texto + "\n");
    }



}
