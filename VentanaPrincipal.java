
package reservaavion;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final Avion avion = new Avion();

    private final Vuelo vuelo = new Vuelo(
            "Bogotá", "Medellín", "08:00", "09:00"
    );

    private final JButton[] botonesAsientos = new JButton[10];

    private final JTextField txtNombre = new JTextField(15);
    private final JTextField txtIdentificacion = new JTextField(15);
    private final JTextField txtNacionalidad = new JTextField(15);

    private final JTextField txtOrigen = new JTextField(10);
    private final JTextField txtDestino = new JTextField(10);
    private final JTextField txtSalida = new JTextField(6);
    private final JTextField txtLlegada = new JTextField(6);

    private final JLabel lblEstado = new JLabel();
    private final JLabel lblOcupacion = new JLabel();

    private final JLabel lblComodidades = new JLabel(
            "Seleccione un asiento para ver sus comodidades."
    );

    private final JTextArea areaReservas = new JTextArea(8, 32);

    private int asientoSeleccionado = -1;

    public VentanaPrincipal() {

        setTitle("Sistema de Reservas - Avión Privado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1020, 730);
        setMinimumSize(new Dimension(900, 680));
        setLocationRelativeTo(null);

        setLayout(new BorderLayout(10, 10));

        add(crearPanelVuelo(), BorderLayout.NORTH);
        add(crearPanelCentral(), BorderLayout.CENTER);
        add(crearPanelReservas(), BorderLayout.EAST);
        add(crearPanelAccionesVuelo(), BorderLayout.SOUTH);

        actualizarInterfaz();
    }

    // PANEL DE INFORMACION DEL VUELO

    private JPanel crearPanelVuelo() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 8)
        );

        panel.setBorder(
                BorderFactory.createTitledBorder("Información del vuelo")
        );

        agregarCampo(panel, "Origen:", txtOrigen, vuelo.getOrigen());
        agregarCampo(panel, "Destino:", txtDestino, vuelo.getDestino());
        agregarCampo(panel, "Salida:", txtSalida, vuelo.getHoraSalida());
        agregarCampo(panel, "Llegada:", txtLlegada, vuelo.getHoraLlegada());

        JButton btnActualizar = new JButton("Actualizar datos");

        btnActualizar.addActionListener(e -> actualizarDatosVuelo());

        panel.add(btnActualizar);

        lblEstado.setFont(
                lblEstado.getFont().deriveFont(Font.BOLD)
        );

        panel.add(lblEstado);

        return panel;
    }

    private void agregarCampo(
            JPanel panel,
            String etiqueta,
            JTextField campo,
            String valor
    ) {

        campo.setText(valor);

        panel.add(new JLabel(etiqueta));
        panel.add(campo);
    }

    // PANEL DE ASIENTOS Y PASAJEROS

    private JPanel crearPanelCentral() {

        JPanel contenedor = new JPanel(new BorderLayout(8, 8));

        contenedor.setBorder(new EmptyBorder(10, 10, 10, 10));

        JPanel mapa = new JPanel(
                new GridLayout(2, 5, 8, 8)
        );

        mapa.setBorder(
                BorderFactory.createTitledBorder(
                        "Seleccione un asiento (1-3 VIP / 4-10 GENERAL)"
                )
        );

        for (int i = 1; i <= 10; i++) {

            final int numero = i;

            JButton boton = new JButton("Asiento " + i);

            boton.setPreferredSize(new Dimension(125, 78));
            boton.setOpaque(true);
            boton.setFocusPainted(false);

            boton.addActionListener(e -> {

                asientoSeleccionado = numero;

                actualizarInterfaz();
            });

            botonesAsientos[i - 1] = boton;

            mapa.add(boton);
        }

        // FORMULARIO DEL PASAJERO

        JPanel formulario = new JPanel(
                new GridLayout(4, 2, 6, 6)
        );

        formulario.setBorder(
                BorderFactory.createTitledBorder("Datos del pasajero")
        );

        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);

        formulario.add(new JLabel("Identificación:"));
        formulario.add(txtIdentificacion);

        formulario.add(new JLabel("Nacionalidad:"));
        formulario.add(txtNacionalidad);

        JButton btnReservar = new JButton(
                "Reservar asiento seleccionado"
        );

        btnReservar.addActionListener(e -> reservar());

        JButton btnCancelar = new JButton(
                "Cancelar reserva seleccionada"
        );

        btnCancelar.addActionListener(e -> cancelarReserva());

        formulario.add(btnReservar);
        formulario.add(btnCancelar);

        // PANEL DE COMODIDADES

        JPanel zonaInferior = new JPanel(
                new BorderLayout(5, 5)
        );

        lblComodidades.setBorder(
                new EmptyBorder(5, 8, 5, 8)
        );

        lblComodidades.setFont(
                lblComodidades.getFont().deriveFont(Font.BOLD)
        );

        zonaInferior.add(formulario, BorderLayout.CENTER);
        zonaInferior.add(lblComodidades, BorderLayout.SOUTH);

        contenedor.add(mapa, BorderLayout.CENTER);
        contenedor.add(zonaInferior, BorderLayout.SOUTH);

        return contenedor;
    }

    // PANEL DE RESERVAS

    private JPanel crearPanelReservas() {

        JPanel panel = new JPanel(new BorderLayout(5, 5));

        panel.setBorder(
                BorderFactory.createTitledBorder("Reservas registradas")
        );

        areaReservas.setEditable(false);
        areaReservas.setLineWrap(true);
        areaReservas.setWrapStyleWord(true);

        panel.add(
                new JScrollPane(areaReservas),
                BorderLayout.CENTER
        );

        panel.setPreferredSize(new Dimension(300, 300));

        return panel;
    }

    // BOTONES DE CONTROL DEL VUELO

    private JPanel crearPanelAccionesVuelo() {

        JPanel panel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 8)
        );

        JButton btnDespegar = new JButton("Despegar vuelo");
        JButton btnAterrizar = new JButton("Aterrizar vuelo");
        JButton btnCancelarVuelo = new JButton("Cancelar vuelo");

        btnDespegar.addActionListener(
                e -> ejecutarAccionVuelo("despegar")
        );

        btnAterrizar.addActionListener(
                e -> ejecutarAccionVuelo("aterrizar")
        );

        btnCancelarVuelo.addActionListener(
                e -> ejecutarAccionVuelo("cancelar")
        );

        panel.add(lblOcupacion);
        panel.add(btnDespegar);
        panel.add(btnAterrizar);
        panel.add(btnCancelarVuelo);

        return panel;
    }

    // ACTUALIZAR INFORMACION DEL VUELO

    private void actualizarDatosVuelo() {

        try {

            vuelo.actualizarDatos(
                    txtOrigen.getText().trim(),
                    txtDestino.getText().trim(),
                    txtSalida.getText().trim(),
                    txtLlegada.getText().trim()
            );

            actualizarInterfaz();

            JOptionPane.showMessageDialog(
                    this,
                    "Datos del vuelo actualizados."
            );

        } catch (RuntimeException ex) {

            mostrarError(ex);
        }
    }

    // REALIZAR RESERVA

    private void reservar() {

        try {

            if (asientoSeleccionado == -1) {

                throw new IllegalStateException(
                        "Primero seleccione un asiento."
                );
            }

            if (vuelo.getEstado() != Vuelo.Estado.PROGRAMADO) {

                throw new IllegalStateException(
                        "No se pueden realizar reservas porque el vuelo no está programado."
                );
            }

            String nombre = txtNombre.getText().trim();
            String identificacion = txtIdentificacion.getText().trim();
            String nacionalidad = txtNacionalidad.getText().trim();

            if (nombre.isEmpty()
                    || identificacion.isEmpty()
                    || nacionalidad.isEmpty()) {

                throw new IllegalArgumentException(
                        "Complete los datos del pasajero."
                );
            }

            Pasajero pasajero;

            if (asientoSeleccionado <= 3) {

                pasajero = new PasajeroVIP(
                        nombre,
                        identificacion,
                        nacionalidad
                );

            } else {

                pasajero = new PasajeroGeneral(
                        nombre,
                        identificacion,
                        nacionalidad
                );
            }

            Reserva reserva = avion.reservarAsiento(
                    asientoSeleccionado,
                    pasajero
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Reserva realizada correctamente.\nCódigo: "
                            + reserva.getCodigo()
            );

            limpiarFormulario();

            actualizarInterfaz();

        } catch (RuntimeException ex) {

            mostrarError(ex);
        }
    }

    // CANCELAR RESERVA

    private void cancelarReserva() {

        try {

            if (asientoSeleccionado == -1) {

                throw new IllegalStateException(
                        "Seleccione el asiento que desea cancelar."
                );
            }

            avion.cancelarReserva(asientoSeleccionado);

            JOptionPane.showMessageDialog(
                    this,
                    "Reserva cancelada correctamente."
            );

            asientoSeleccionado = -1;

            actualizarInterfaz();

        } catch (RuntimeException ex) {

            mostrarError(ex);
        }
    }

    // CONTROL DEL ESTADO DEL VUELO

    private void ejecutarAccionVuelo(String accion) {

        try {

            switch (accion) {

                case "despegar" ->
                        vuelo.despegarVuelo();

                case "aterrizar" ->
                        vuelo.aterrizarVuelo();

                case "cancelar" ->
                        vuelo.cancelarVuelo();

                default ->
                        throw new IllegalArgumentException(
                                "Acción desconocida."
                        );
            }

            actualizarInterfaz();

            JOptionPane.showMessageDialog(
                    this,
                    "Estado del vuelo: " + vuelo.getEstado()
            );

        } catch (RuntimeException ex) {

            mostrarError(ex);
        }
    }

    // ACTUALIZAR TODA LA INTERFAZ

    private void actualizarInterfaz() {

        for (Asiento asiento : avion.getAsientos()) {

            JButton boton = botonesAsientos[
                    asiento.getNumero() - 1
            ];

            String texto = "<html><center>Asiento "
                    + asiento.getNumero()
                    + "<br>" + asiento.getCategoria()
                    + "<br>"
                    + (asiento.estaOcupado()
                    ? "OCUPADO" : "DISPONIBLE")
                    + "</center></html>";

            boton.setText(texto);

            if (asiento.estaOcupado()) {

                boton.setBackground(
                        new Color(220, 90, 90)
                );

            } else if (
                    asiento.getCategoria().equals("VIP")
            ) {

                boton.setBackground(
                        new Color(120, 200, 120)
                );

            } else {

                boton.setBackground(
                        new Color(245, 220, 90)
                );
            }

            boton.setBorder(
                    asiento.getNumero() == asientoSeleccionado
                    ? BorderFactory.createLineBorder(Color.BLUE, 3)
                    : UIManager.getBorder("Button.border")
            );
        }

        // MOSTRAR COMODIDADES DEL ASIENTO SELECCIONADO

        if (asientoSeleccionado == -1) {

            lblComodidades.setText(
                    "Seleccione un asiento para ver sus comodidades."
            );

        } else {

            Asiento elegido = avion.obtenerAsiento(
                    asientoSeleccionado
            );

            lblComodidades.setText(
                    "Asiento " + elegido.getNumero()
                    + " (" + elegido.getCategoria() + "): "
                    + elegido.getDescripcionComodidades()
            );
        }

        lblEstado.setText(
                "Estado: " + vuelo.getEstado()
        );

        lblOcupacion.setText(
                "Ocupación: " + avion.contarOcupados() + "/10"
        );

        StringBuilder textoReservas = new StringBuilder();

        for (Reserva reserva : avion.getReservas()) {

            textoReservas.append(reserva).append("\n");
        }

        areaReservas.setText(textoReservas.toString());

        boolean editable =
                vuelo.getEstado() == Vuelo.Estado.PROGRAMADO;

        txtOrigen.setEditable(editable);
        txtDestino.setEditable(editable);
        txtSalida.setEditable(editable);
        txtLlegada.setEditable(editable);
    }

    // LIMPIAR FORMULARIO

    private void limpiarFormulario() {

        txtNombre.setText("");
        txtIdentificacion.setText("");
        txtNacionalidad.setText("");

        asientoSeleccionado = -1;
    }

    // MOSTRAR MENSAJES DE ERROR

    private void mostrarError(RuntimeException ex) {

        JOptionPane.showMessageDialog(
                this,
                ex.getMessage(),
                "No se pudo realizar la operación",
                JOptionPane.WARNING_MESSAGE
        );
    }
}
