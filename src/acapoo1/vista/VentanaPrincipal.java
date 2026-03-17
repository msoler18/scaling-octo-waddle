package acapoo1.vista;

import acapoo1.modelo.Estudiante;
import acapoo1.modelo.InterpretadorNotas;
import acapoo1.persistencia.RepositorioRegistros;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Ventana principal de la aplicación: formulario de estudiante, botones CRUD y tabla de reporte.
 */
public class VentanaPrincipal extends JFrame {

    private static final String[] COLUMNAS = {
            "Nombre", "Asignatura", "Nota 1", "Nota 2", "Promedio", "Interpretación"
    };
    private static final double NOTA_MIN = 0.0;
    private static final double NOTA_MAX = 5.0;

    private final RepositorioRegistros repositorio;
    private final InterpretadorNotas interpretador;

    private JTextField campoNombre;
    private JTextField campoAsignatura;
    private JTextField campoNota1;
    private JTextField campoNota2;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private int filaSeleccionada = -1;

    public VentanaPrincipal(RepositorioRegistros repositorio, InterpretadorNotas interpretador) {
        this.repositorio = repositorio;
        this.interpretador = interpretador;
        setTitle("Cálculo de Nota Definitiva - ACA POO1");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);
        construirInterfaz();
        refrescarTabla();
    }

    private void construirInterfaz() {
        JPanel panelForm = new JPanel(new GridLayout(4, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del estudiante"));

        panelForm.add(new JLabel("Nombre:"));
        campoNombre = new JTextField(20);
        panelForm.add(campoNombre);

        panelForm.add(new JLabel("Asignatura:"));
        campoAsignatura = new JTextField(20);
        panelForm.add(campoAsignatura);

        panelForm.add(new JLabel("Nota 1:"));
        campoNota1 = new JTextField(5);
        panelForm.add(campoNota1);

        panelForm.add(new JLabel("Nota 2:"));
        campoNota2 = new JTextField(5);
        panelForm.add(campoNota2);

        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");

        btnGuardar.addActionListener(e -> onGuardar());
        btnActualizar.addActionListener(e -> onActualizar());
        btnEliminar.addActionListener(e -> onEliminar());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        modeloTabla = new DefaultTableModel(COLUMNAS, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = tabla.getSelectedRow();
                filaSeleccionada = row;
                if (row >= 0) {
                    cargarFilaEnFormulario(row);
                }
            }
        });

        JPanel panelNorte = new JPanel(new BorderLayout(5, 5));
        panelNorte.add(panelForm, BorderLayout.CENTER);
        panelNorte.add(panelBotones, BorderLayout.SOUTH);

        add(panelNorte, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    private void cargarFilaEnFormulario(int row) {
        List<Estudiante> lista = repositorio.listar();
        if (row < 0 || row >= lista.size()) return;
        Estudiante e = lista.get(row);
        campoNombre.setText(e.getNombre());
        campoAsignatura.setText(e.getAsignatura());
        campoNota1.setText(String.valueOf(e.getNota1()));
        campoNota2.setText(String.valueOf(e.getNota2()));
    }

    private void limpiarFormulario() {
        campoNombre.setText("");
        campoAsignatura.setText("");
        campoNota1.setText("");
        campoNota2.setText("");
        filaSeleccionada = -1;
        tabla.clearSelection();
    }

    private void refrescarTabla() {
        modeloTabla.setRowCount(0);
        for (Estudiante e : repositorio.listar()) {
            modeloTabla.addRow(new Object[]{
                    e.getNombre(),
                    e.getAsignatura(),
                    e.getNota1(),
                    e.getNota2(),
                    e.getPromedio(),
                    e.getInterpretacion()
            });
        }
    }

    private boolean validarFormulario() {
        String nombre = campoNombre.getText() == null ? "" : campoNombre.getText().trim();
        String asignatura = campoAsignatura.getText() == null ? "" : campoAsignatura.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre del estudiante.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (asignatura.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre de la asignatura.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return false;
        }
        double n1;
        double n2;
        try {
            n1 = Double.parseDouble(campoNota1.getText().trim().replace(",", "."));
            n2 = Double.parseDouble(campoNota2.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Las notas deben ser números válidos.",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (n1 < NOTA_MIN || n1 > NOTA_MAX || n2 < NOTA_MIN || n2 > NOTA_MAX) {
            JOptionPane.showMessageDialog(this,
                    "Las notas deben estar entre " + NOTA_MIN + " y " + NOTA_MAX + ".",
                    "Rango inválido", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        return true;
    }

    private Estudiante crearEstudianteDesdeFormulario() {
        String nombre = campoNombre.getText().trim();
        String asignatura = campoAsignatura.getText().trim();
        double n1 = Double.parseDouble(campoNota1.getText().trim().replace(",", "."));
        double n2 = Double.parseDouble(campoNota2.getText().trim().replace(",", "."));
        return new Estudiante(nombre, asignatura, n1, n2, interpretador);
    }

    private void onGuardar() {
        if (!validarFormulario()) return;
        Estudiante est = crearEstudianteDesdeFormulario();
        repositorio.guardar(est);
        refrescarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Registro guardado correctamente.",
                "Guardar", JOptionPane.INFORMATION_MESSAGE);
    }

    private void onActualizar() {
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro en la tabla para actualizar.",
                    "Selección requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarFormulario()) return;
        Estudiante est = crearEstudianteDesdeFormulario();
        repositorio.actualizar(filaSeleccionada, est);
        refrescarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Registro actualizado correctamente.",
                "Actualizar", JOptionPane.INFORMATION_MESSAGE);
    }

    private void onEliminar() {
        if (filaSeleccionada < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un registro en la tabla para eliminar.",
                    "Selección requerida", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "¿Eliminar el registro seleccionado?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (confirm != JOptionPane.YES_OPTION) return;
        repositorio.eliminar(filaSeleccionada);
        refrescarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Registro eliminado correctamente.",
                "Eliminar", JOptionPane.INFORMATION_MESSAGE);
    }
}
