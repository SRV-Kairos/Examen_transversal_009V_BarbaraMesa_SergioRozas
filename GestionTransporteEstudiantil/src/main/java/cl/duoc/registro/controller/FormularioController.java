package cl.duoc.registro.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import cl.duoc.registro.dao.*;
import cl.duoc.registro.model.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import cl.duoc.registro.controller.MainController;
import javafx.util.StringConverter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;


public class FormularioController {


    // Declaración

    private final VehiculoDAO vehiculoDAO = new VehiculoDAOMySQL();

    private final ApoderadoDAO apoderadoDAO = new ApoderadoDAOMySQL();

    private final TransportistaDAO transportistaDAO = new TransportistaDAOMySQL();

    private final EstudianteDAO estudianteDAO = new EstudianteDAOMySQL();

    private MainController mainController;

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    //Selector de registro
    @FXML
    private ComboBox<String> cmbSeleccionarTipoRegistro;

    // Títulos de las secciones
    @FXML
    private Label lblTituloConjunto1;

    @FXML
    private Label lblTituloConjunto2;

    // Etiquetas de los campos
    @FXML private Label lblCampo1;
    @FXML private Label lblCampo2;
    @FXML private Label lblCampo3;
    @FXML private Label lblCampo4;
    @FXML private Label lblCampo5;
    @FXML private Label lblCampo6;
    @FXML private Label lblCampo7;
    @FXML private Label lblCampo8;
    @FXML private Label lblCampo9;
    @FXML private Label lblCampo10;
    @FXML private Label lblCampo11;

    // Entradas de texto
    @FXML private TextField txtCampo1;
    @FXML private TextField txtCampo2;
    @FXML private TextField txtCampo3;
    @FXML private TextField txtCampo4;
    @FXML private TextField txtCampo5;
    @FXML private TextField txtCampo6;
    @FXML private TextField txtCampo7;
    @FXML private TextField txtCampo8;
    @FXML private TextField txtCampo9;
    @FXML private TextField txtCampo10;
    @FXML private TextField txtCampo11;

    // Date picker y combo box para transportista/estudiante
    @FXML private DatePicker dpCampo7;
    @FXML private DatePicker dpCampo8;
    @FXML private DatePicker dpCampo92;

    @FXML private ComboBox<Vehiculo> cmbCampo9;
    @FXML private ComboBox<Apoderado> cmbCampo10;
    @FXML private ComboBox<Vehiculo> cmbCampo11;

    // Cargar vehiculos en combo box del campo 9
    private void cargarVehiculosCombo() {
        try {
            List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();

            ObservableList<Vehiculo> datos =
                    FXCollections.observableArrayList();

            datos.addAll(vehiculos);

            cmbCampo9.setItems(datos);

            cmbCampo9.setConverter(new StringConverter<Vehiculo>() {
                @Override
                public String toString(Vehiculo vehiculo) {
                    if (vehiculo == null) {
                        return "";
                    }

                    return vehiculo.getPatente() + " - "
                            + vehiculo.getModelo();
                }

                @Override
                public Vehiculo fromString(String texto) {
                    return null;
                }
            });
        } catch (PersistenciaException e) {
            mostrarAlerta(
                    "Error al cargar vehículos",
                    e.getMessage()
            );

        }
    }

    // Cargar combo box del campo 10 y 11

    private void cargarApoderadoCombo() {
        try {
            List<Apoderado> apoderados = apoderadoDAO.obtenerTodos();

            cmbCampo10.setItems(
                    FXCollections.observableArrayList(apoderados)
            );

            cmbCampo10.setConverter(new StringConverter<Apoderado>() {
                @Override
                public String toString(Apoderado apoderado) {
                    if (apoderado == null) return "";

                    return apoderado.getNombre() + " "
                            + apoderado.getApellido() + " - "
                            + apoderado.getRut();
                }

                @Override
                public Apoderado fromString(String texto) {
                    return null;
                }
            });
        } catch (PersistenciaException e) {
            mostrarAlerta("Error al cargar apoderados", e.getMessage());
        }
    }

    private void cargarVehiculosComboEstudiante() {
        try {
            List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();

            cmbCampo11.setItems(
                    FXCollections.observableArrayList(vehiculos)
            );

            cmbCampo11.setConverter(new StringConverter<Vehiculo>() {
                @Override
                public String toString(Vehiculo vehiculo) {
                    if (vehiculo == null) return "";

                    return vehiculo.getPatente() + " - "
                            + vehiculo.getModelo();
                }

                @Override
                public Vehiculo fromString(String texto) {
                    return null;
                }
            });
        } catch (PersistenciaException e) {
            mostrarAlerta( "Error al cargar vehículos", e.getMessage());
        }
    }




    //Inicializar formulario

    @FXML private void initialize() {

        cmbSeleccionarTipoRegistro.getItems().addAll(
                "Vehículo",
                "Apoderado",
                "Transportista",
                "Estudiante"
        );

        ocultarCampos();
    }

    // Ocultar todos los campos al iniciar
    @FXML private void ocultarCampos() {

        Label[] etiquetas = {
                lblCampo1, lblCampo2, lblCampo3, lblCampo4, lblCampo5,
                lblCampo6, lblCampo7, lblCampo8, lblCampo9, lblCampo10,
                lblCampo11
        };

        TextField[] campos = {
                txtCampo1, txtCampo2, txtCampo3, txtCampo4, txtCampo5,
                txtCampo6, txtCampo7, txtCampo8, txtCampo9, txtCampo10,
                txtCampo11
        };

        for (int i = 0; i < etiquetas.length; i++) {
            etiquetas[i].setVisible(false);
            etiquetas[i].setManaged(false);

            campos[i].setVisible(false);
            campos[i].setManaged(false);
        }

        lblTituloConjunto1.setVisible(false);
        lblTituloConjunto1.setManaged(false);

        lblTituloConjunto2.setVisible(false);
        lblTituloConjunto2.setManaged(false);

        dpCampo7.setVisible(false);
        dpCampo7.setManaged(false);

        dpCampo8.setVisible(false);
        dpCampo8.setManaged(false);

        dpCampo92.setVisible(false);
        dpCampo92.setManaged(false);

        cmbCampo9.setVisible(false);
        cmbCampo9.setManaged(false);

        cmbCampo10.setVisible(false);
        cmbCampo10.setManaged(false);

        cmbCampo11.setVisible(false);
        cmbCampo11.setManaged(false);


    }

    // Configurar campos según la entidad seleccionada.

    @FXML private void cmbTipoRegistro() {

        String tipo = cmbSeleccionarTipoRegistro.getValue();

        ocultarCampos();

        if (tipo == null) {
            return;
        }

        switch (tipo) {

            case "Vehículo":
                configurarVehiculo();
                break;

            case "Apoderado":
                configurarApoderado();
                break;

            case "Transportista":
                configurarTransportista();
                break;

            case "Estudiante":
                configurarEstudiante();
                break;
        }
    }

    // Configuracion individual de tipo de registros

    private void configurarVehiculo() {

        lblTituloConjunto1.setText("Informacion del Vehículo");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        mostrarCampo(1, "Patente");
        mostrarCampo(2, "Modelo");
        mostrarCampo(3, "Color");
        mostrarCampo(4, "Revisión Técnica");
        mostrarCampo(5, "Capacidad de Estudiantes");
    }

    private void configurarApoderado() {
        lblTituloConjunto1.setText("Informacion Personal");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        lblTituloConjunto2.setText("");
        lblTituloConjunto2.setVisible(true);
        lblTituloConjunto2.setManaged(true);

        mostrarCampo(1, "Nombre");
        mostrarCampo(2, "Apellido");
        mostrarCampo(3, "RUT");
        mostrarCampo(4, "Dirección");
        mostrarCampo(5, "Teléfono");
        mostrarCampo(6, "Correo electrónico");


    }

    private void configurarTransportista() {
        lblTituloConjunto1.setText("Informacion Personal");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        lblTituloConjunto2.setText("Informacion del transportísta");
        lblTituloConjunto2.setVisible(true);
        lblTituloConjunto2.setManaged(true);

        mostrarCampo(1, "Nombre");
        mostrarCampo(2, "Apellido");
        mostrarCampo(3, "RUT");
        mostrarCampo(4, "Dirección");
        mostrarCampo(5, "Teléfono");
        mostrarCampo(6, "Tipo de licencia");
        mostrarCampo(7, "Vigencia de la licencia");
        mostrarCampo(8, "Correo electrónico");
        mostrarCampo(9, "Vehículo asignado");

        //Reemplazar el texto por fecha en el campo 7
        txtCampo7.setVisible(false);
        txtCampo7.setManaged(false);

        dpCampo7.setVisible(true);
        dpCampo7.setManaged(true);

        //Reemplazar el texto por combo box en el campo 9

        txtCampo9.setVisible(false);
        txtCampo9.setManaged(false);

        cmbCampo9.setVisible(true);
        cmbCampo9.setManaged(true);

        cargarVehiculosCombo();
    }

    private void configurarEstudiante() {
        lblTituloConjunto1.setText("Informacion Personal");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        lblTituloConjunto2.setText("Informacion del servicio");
        lblTituloConjunto2.setVisible(true);
        lblTituloConjunto2.setManaged(true);

        mostrarCampo(1, "Nombre");
        mostrarCampo(2, "Apellido");
        mostrarCampo(3, "RUT");
        mostrarCampo(4, "Dirección");
        mostrarCampo(5, "Teléfono");
        mostrarCampo(6, "Curso");
        mostrarCampo(7, "Fecha de nacimiento");
        mostrarCampo(8, "Fecha de inicio");
        mostrarCampo(9, "Fecha de término (Opcional)");
        mostrarCampo(10, "Apoderado");
        mostrarCampo(11, "Vehículo");

        //cambios de visibilidad

        txtCampo7.setVisible(false);
        txtCampo7.setManaged(false);
        dpCampo7.setVisible(true);
        dpCampo7.setManaged(true);

        txtCampo8.setVisible(false);
        txtCampo8.setManaged(false);
        dpCampo8.setVisible(true);
        dpCampo8.setManaged(true);

        txtCampo9.setVisible(false);
        txtCampo9.setManaged(false);
        dpCampo92.setVisible(true);
        dpCampo92.setManaged(true);

        // Relaciones
        txtCampo10.setVisible(false);
        txtCampo10.setManaged(false);
        cmbCampo10.setVisible(true);
        cmbCampo10.setManaged(true);

        txtCampo11.setVisible(false);
        txtCampo11.setManaged(false);
        cmbCampo11.setVisible(true);
        cmbCampo11.setManaged(true);

        cargarApoderadoCombo();
        cargarVehiculosComboEstudiante();
    }

    // Mostrar un campo específico
    private void mostrarCampo(int numero, String etiqueta) {

        Label[] etiquetas = {
                lblCampo1, lblCampo2, lblCampo3, lblCampo4, lblCampo5,
                lblCampo6, lblCampo7, lblCampo8, lblCampo9, lblCampo10,
                lblCampo11
        };

        TextField[] campos = {
                txtCampo1, txtCampo2, txtCampo3, txtCampo4, txtCampo5,
                txtCampo6, txtCampo7, txtCampo8, txtCampo9, txtCampo10,
                txtCampo11
        };

        int indice = numero -1;

        etiquetas[indice].setText(etiqueta);
        etiquetas[indice].setVisible(true);
        etiquetas[indice].setManaged(true);

        campos[indice].clear();
        campos[indice].setVisible(true);
        campos[indice].setManaged(true);
    }

    // Volver a la vista principal / Cancelar registro
    @FXML private void btnCancelarRegistro() {

    }

    // Validar y guardar registro
    @FXML private void btnTerminarRegistro() {

        String tipo = cmbSeleccionarTipoRegistro.getValue();

        if ("Vehículo".equals(tipo)) {

            try {
                String patente            =     txtCampo1.getText().trim();
                String modelo             =     txtCampo2.getText().trim();
                String color              =     txtCampo3.getText().trim();

                LocalDate revisionTecnica =     LocalDate.parse(txtCampo4.getText().trim());
                int capacidadEstudiantes  =     Integer.parseInt(txtCampo5.getText().trim());

                Vehiculo vehiculo = new Vehiculo(
                        patente,
                        modelo,
                        color,
                        revisionTecnica,
                        capacidadEstudiantes
                );

                vehiculoDAO.insertar(vehiculo);

                if (mainController != null) {
                    mainController.configurarTablaVehiculos();
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Registro exitoso.");
                alert.setHeaderText("Vehículo registrado correctamente.");
                alert.setContentText("ID asignado: " + vehiculo.getId());
                alert.showAndWait();

            } catch (DateTimeParseException e) {
                mostrarAlerta("Fecha inválida",
                        "Utiliza el formato AAAA-MM-DD.");

            } catch (NumberFormatException e) {
                mostrarAlerta("Capacidad inválida",
                        "La capacidad debe ser un número entero.");

            } catch (IllegalArgumentException | PersistenciaException e) {
                mostrarAlerta("Error al registrar",
                        e.getMessage());
            }

        } else if ("Apoderado".equals(tipo)) {

            try {
                String nombre               = txtCampo1.getText().trim();
                String apellido             = txtCampo2.getText().trim();
                String rut                  = txtCampo3.getText().trim();
                String direccion            = txtCampo4.getText().trim();
                String telefono             = txtCampo5.getText().trim();
                String email                = txtCampo6.getText().trim();

                Apoderado apoderado = new Apoderado(
                        nombre,
                        apellido,
                        rut,
                        direccion,
                        telefono,
                        email
                );

                apoderadoDAO.insertar(apoderado);

                if (mainController != null) {
                    mainController.configurarTablaApoderados ();
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Registro exitoso.");
                alert.setHeaderText("Apoderado registrado correctamente.");
                alert.setContentText("ID asignado: " + apoderado.getId());
                alert.showAndWait();

            }  catch (IllegalArgumentException | PersistenciaException e) {
                mostrarAlerta("Error al registrar",
                        e.getMessage());
            }
        } else if ("Transportista".equals(tipo)) {

            try {
                String nombre               = txtCampo1.getText().trim();
                String apellido             = txtCampo2.getText().trim();
                String rut                  = txtCampo3.getText().trim();
                String direccion            = txtCampo4.getText().trim();
                String telefono             = txtCampo5.getText().trim();

                String tipoLicencia         = txtCampo6.getText().trim();
                LocalDate vigenciaLicencia  = dpCampo7.getValue();
                String email                = txtCampo8.getText().trim();

                Vehiculo vehiculoSeleccionado = cmbCampo9.getValue();

                if (vigenciaLicencia == null) {
                    throw new IllegalArgumentException(
                            "Debes seleccionar la vigencia de la licencia."
                    );
                }

                if (vehiculoSeleccionado == null) {
                    throw new IllegalArgumentException(
                            "Debes seleccionar un vehículo."
                    );
                }

                Transportista transportista = new Transportista(
                        nombre,
                        apellido,
                        rut,
                        direccion,
                        telefono,
                        tipoLicencia,
                        vigenciaLicencia,
                        email,
                        vehiculoSeleccionado.getId()
                );

                transportistaDAO.insertar(transportista);

                if (mainController != null) {
                    mainController.configurarTablaTransportistas();
                }

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Registro exitoso");
                alert.setHeaderText("Transportista registrado correctamente");
                alert.setContentText("ID asignado: " + transportista.getId());
                alert.showAndWait();

            }  catch (IllegalArgumentException | PersistenciaException e) {
                mostrarAlerta("Error al registrar transportista",
                        e.getMessage());
            }
        } else if ("Estudiante".equals(tipo)) {

            try {

                String nombre               = txtCampo1.getText().trim();
                String apellido             = txtCampo2.getText().trim();
                String rut                  = txtCampo3.getText().trim();
                String direccion            = txtCampo4.getText().trim();
                String telefono             = txtCampo5.getText().trim();
                String curso                = txtCampo6.getText().trim();

                LocalDate fechaNacimiento   = dpCampo7.getValue();
                LocalDate fechaInicio       = dpCampo8.getValue();
                LocalDate fechaTermino      = dpCampo92.getValue();

                Apoderado apoderado         = cmbCampo10.getValue();
                Vehiculo vehiculo           = cmbCampo11.getValue();

                if (apoderado == null || vehiculo == null) {
                    throw new IllegalArgumentException(
                            "Debes seleccionar un apoderado y un vehículo."
                    );
                }

                Estudiante estudiante = new Estudiante(
                        nombre, apellido, rut, direccion, telefono,
                        curso, fechaInicio, fechaTermino, fechaNacimiento,
                        apoderado.getId(), vehiculo.getId()
                );

                estudianteDAO.insertar(estudiante);

                mainController.configurarTablaEstudiantes();

                mostrarAlerta("Éxito", "Alumno registrado correctamente.");

            } catch (IllegalArgumentException e) {

                e.printStackTrace();
                mostrarAlerta("Error de validación", e.getMessage());

            } catch (PersistenciaException e) {

                e.printStackTrace();
                mostrarAlerta("Error de persistencia", e.getMessage());

            }
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
