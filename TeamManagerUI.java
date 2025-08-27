/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package miembrosequipoprogramacion;

/**
 *
 * @author umg
 */

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

import model.Cargo;
import model.Miembro;
import service.EquipoService;



public class TeamManagerUI extends JFrame {
    private final EquipoService service = new EquipoService();

    // Componentes
    private final DefaultListModel<Miembro> listModel = new DefaultListModel<>();
    private final JList<Miembro> miembroJList = new JList<>(listModel);

    private final JTextField nombreField = new JTextField(15);
    private final JSpinner edadSpinner = new JSpinner(new SpinnerNumberModel(25, 0, 150, 1));
    private final JComboBox<Cargo> cargoCombo = new JComboBox<>(Cargo.values());

    // Botones
    private final JButton añadirBtn = new JButton("Añadir");
    private final JButton borrarBtn = new JButton("Borrar");
    private final JButton modificarBtn = new JButton("Modificar");
    private final JButton mostrarTodosBtn = new JButton("Mostrar todos");
    private final JButton contarBtn = new JButton("Total");
    private final JButton mediaBtn = new JButton("Media edad");
    private final JButton buscarBtn = new JButton("Buscar por cargo");
    private final JButton limpiarBtn = new JButton("Limpiar campos");

    public TeamManagerUI() {
        super("Gestión Equipo de Programación");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 450);
        setLocationRelativeTo(null);

      
        miembroJList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane listScroll = new JScrollPane(miembroJList);
        listScroll.setPreferredSize(new Dimension(330, 300));

       
        JPanel form = new JPanel();
        form.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4,4,4,4);
        c.gridx = 0; c.gridy = 0; c.anchor = GridBagConstraints.LINE_END;
        form.add(new JLabel("Nombre:"), c);
        c.gridx = 1; c.anchor = GridBagConstraints.LINE_START;
        form.add(nombreField, c);

        c.gridx = 0; c.gridy++;
        c.anchor = GridBagConstraints.LINE_END;
        form.add(new JLabel("Edad:"), c);
        c.gridx = 1; c.anchor = GridBagConstraints.LINE_START;
        form.add(edadSpinner, c);

        c.gridx = 0; c.gridy++;
        c.anchor = GridBagConstraints.LINE_END;
        form.add(new JLabel("Cargo:"), c);
        c.gridx = 1; c.anchor = GridBagConstraints.LINE_START;
        form.add(cargoCombo, c);

      
        JPanel botonesPanel = new JPanel(new GridLayout(0,1,4,4));
        botonesPanel.add(añadirBtn);
        botonesPanel.add(modificarBtn);
        botonesPanel.add(borrarBtn);
        botonesPanel.add(mostrarTodosBtn);
        botonesPanel.add(contarBtn);
        botonesPanel.add(mediaBtn);
        botonesPanel.add(buscarBtn);
        botonesPanel.add(limpiarBtn);

        c.gridx = 0; c.gridy++;
        c.gridwidth = 2;
        form.add(botonesPanel, c);

      
        getContentPane().setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        getContentPane().add(listScroll);
        getContentPane().add(form);

    
        añadirBtn.addActionListener(this::accionAñadir);
        borrarBtn.addActionListener(this::accionBorrar);
        modificarBtn.addActionListener(this::accionModificar);
        mostrarTodosBtn.addActionListener(e -> refrescarLista(service.listarTodos()));
        contarBtn.addActionListener(e -> JOptionPane.showMessageDialog(this, "Total: " + service.total()));
        mediaBtn.addActionListener(e ->
                JOptionPane.showMessageDialog(this, String.format("Edad media: %.2f", service.mediaEdad()))
        );
        buscarBtn.addActionListener(this::accionBuscarPorCargo);
        limpiarBtn.addActionListener(e -> limpiarCampos());

        miembroJList.addListSelectionListener(this::seleccionLista);
    }

    private void accionAñadir(ActionEvent e) {
        String nombre = nombreField.getText().trim();
        int edad = (int) edadSpinner.getValue();
        Cargo cargo = (Cargo) cargoCombo.getSelectedItem();
        if (nombre.isEmpty()) { JOptionPane.showMessageDialog(this, "Nombre obligatorio"); return; }
        Miembro m = new Miembro(nombre, edad, cargo);
        service.añadir(m);
        refrescarLista(service.listarTodos());
        limpiarCampos();
    }

    private void accionBorrar(ActionEvent e) {
        int idx = miembroJList.getSelectedIndex();
        if (idx == -1) { JOptionPane.showMessageDialog(this, "Selecciona un miembro para borrar"); return; }
        service.eliminar(idx);
        refrescarLista(service.listarTodos());
        limpiarCampos();
    }

    private void accionModificar(ActionEvent e) {
        int idx = miembroJList.getSelectedIndex();
        if (idx == -1) { JOptionPane.showMessageDialog(this, "Selecciona un miembro a modificar"); return; }
        String nombre = nombreField.getText().trim();
        int edad = (int) edadSpinner.getValue();
        Cargo cargo = (Cargo) cargoCombo.getSelectedItem();
        if (nombre.isEmpty()) { JOptionPane.showMessageDialog(this, "Nombre obligatorio"); return; }
        service.modificar(idx, new Miembro(nombre, edad, cargo));
        refrescarLista(service.listarTodos());
    }

    private void accionBuscarPorCargo(ActionEvent e) {
        Cargo cargo = (Cargo) JOptionPane.showInputDialog(this, "Elige cargo", "Buscar por cargo",
                JOptionPane.QUESTION_MESSAGE, null, Cargo.values(), Cargo.PROGRAMADOR_JUNIOR);
        if (cargo == null) return;
        List<Miembro> encontrados = service.buscarPorCargo(cargo);
        refrescarLista(encontrados);
    }

    private void refrescarLista(List<Miembro> datos) {
        listModel.clear();
        datos.forEach(listModel::addElement);
    }

    private void limpiarCampos() {
        nombreField.setText("");
        edadSpinner.setValue(25);
        cargoCombo.setSelectedIndex(0);
        miembroJList.clearSelection();
    }

    private void seleccionLista(ListSelectionEvent ev) {
        if (!ev.getValueIsAdjusting()) {
            Miembro seleccionado = miembroJList.getSelectedValue();
            if (seleccionado != null) {
                nombreField.setText(seleccionado.getNombre());
                edadSpinner.setValue(seleccionado.getEdad());
                cargoCombo.setSelectedItem(seleccionado.getCargo());
            }
        }
    }
}