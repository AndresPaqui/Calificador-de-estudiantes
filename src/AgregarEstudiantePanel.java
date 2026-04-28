import javax.swing.*;
import java.awt.*;

public class AgregarEstudiantePanel extends JPanel {
    private JTextField campoNombre, txtN1, txtN2, txtN3;
    private JTextArea areResultado;
    private JButton btnGuardar = new JButton("Guardar");
    private int LIMITE_ESTUDIANTES = 3;
    private Estudiante[] estudiante = new Estudiante[LIMITE_ESTUDIANTES];

    //Controlar ingreso de estudiantes
    int numEstRegistrados = 0;

    public AgregarEstudiantePanel(Sistema sis, MostrarNotasPanel mNotas) {
        //Configurar ventana
        setLayout(new GridLayout(0, 2)); //Dos columnas

        //Agregar componentes al panel
        add(new JLabel("Nombre:")); //Pedir nombre
        campoNombre = new JTextField();
        add(campoNombre);

        add(new JLabel("Nota 1:"));
        txtN1 = new JTextField();
        add(txtN1);

        add(new JLabel("Nota2:"));
        txtN2 = new JTextField();
        add(txtN2);

        add(new JLabel("Nota3"));
        txtN3 = new JTextField();
        add(txtN3);

        areResultado = new JTextArea();
        add(new JScrollPane(areResultado));

        add(btnGuardar);

        //Logica del boton agregar

        btnGuardar.addActionListener(e -> {

            try {
                if(numEstRegistrados >= LIMITE_ESTUDIANTES) {
                    JOptionPane.showMessageDialog(this,"Numero maximo de estudiantes registrados", "MAXIMO DE ESTUDIANTES", JOptionPane.WARNING_MESSAGE);

                    areResultado.append("Estudiante no registrado.\nAlcanzo el numero maximo de estudiantes registrados");
                    return;
                }

                String nombre = campoNombre.getText();

                double n1 = Double.parseDouble(txtN1.getText());
                double n2 = Double.parseDouble(txtN2.getText());
                double n3 = Double.parseDouble(txtN3.getText());

                if(n1 > 10 || n1 < 0 || n2 > 10 || n2 < 0 || n3 < 0 || n3 > 10) {
                    JOptionPane.showMessageDialog(this, "Las notas deben estar entre 0 - 10\n**Estudiante no registrado**", "DATO INCORRECTO",JOptionPane.ERROR_MESSAGE);

                    return;
                }

                double promedio = sis.calcularPromedio(n1, n2, n3);

                estudiante[numEstRegistrados] = new Estudiante(nombre, n1, n2, n3, promedio);
                numEstRegistrados += 1; //Aumentar el nunmero de estudiantes registrados

                String datosMostrar =  String.format("%-20s | %-10.2f | %-10.2f | %-10.2f | %-10.2f | %-10s", nombre, n1, n2, n3, promedio, promedio > 6 ? "Aprobado": "Repobado");
                mNotas.agregarEstudiantePanel(datosMostrar);

                String mensajeResultado = String.format("Estudiante: %s agregado con exito!! \n Promedio: %.2f\n--------------------------------------\n", nombre, promedio);
                areResultado.append(mensajeResultado);

                campoNombre.setText("");
                txtN1.setText("");
                txtN2.setText("");
                txtN3.setText("");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Por favor inserta numeros validos en notas", "¿ERE BOBO?", JOptionPane.QUESTION_MESSAGE);
            }
        });
    }

}
