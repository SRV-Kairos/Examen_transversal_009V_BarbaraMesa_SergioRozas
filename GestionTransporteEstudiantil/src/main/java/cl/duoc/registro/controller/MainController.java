package cl.duoc.registro.controller;

import cl.duoc.registro.App;
import cl.duoc.registro.model.*;
import cl.duoc.registro.dao.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.stage.Modality;
import javafx.stage.Stage;
import cl.duoc.registro.controller.FormularioController;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class MainController {

    @FXML
    private TableView<Object> tablaRegistros;

    @FXML
    private ComboBox<String> cmbBusqueda;

    // Cambios de Vista

    public void editarRegistro(ActionEvent actionEvent) {
    }

    @FXML
    public void nuevoRegistro() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "../view/formulario-view.fxml"
                    )
            );

            Parent root = loader.load();

            FormularioController controller = loader.getController();
            controller.setMainController(this);

            Stage ventana = new Stage();
            ventana.setTitle("Registrar nuevo elemento");
            ventana.initOwner(tablaRegistros.getScene().getWindow());
            ventana.initModality(Modality.WINDOW_MODAL);

            Scene escena = new Scene(root);
            ventana.setScene(escena);
            ventana.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();

            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("No se pudo abrir el formulario");
            alerta.setContentText(e.toString());
            alerta.showAndWait();
        }
    }



    //================================
    // Configuracion de tablas
    //================================

    private final EstudianteDAO estudianteDAO = new EstudianteDAOMySQL();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAOMySQL();
    private final TransportistaDAO transportistaDAO = new TransportistaDAOMySQL();
    private final ApoderadoDAO apoderadoDAO = new ApoderadoDAOMySQL();

    @FXML
    private Button btnEditarRegistro;

    public void configurarTablaEstudiantes() {
        tablaRegistros.getColumns().clear();

        TableColumn<Object, Integer> colID = new TableColumn<> ("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Object, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Object, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Object, String> colRut = new TableColumn<>("Rut");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));

        TableColumn<Object, String> colCurso = new TableColumn<>("Curso");
        colCurso.setCellValueFactory(new PropertyValueFactory<>("curso"));

        TableColumn<Object, LocalDate> colFechaInicio = new TableColumn<>("Fecha de Inicio");
        colFechaInicio.setCellValueFactory(new PropertyValueFactory<>("fechaInicio"));

        TableColumn<Object, LocalDate> colFechaTermino = new TableColumn<>("Fecha Termino");
        colFechaTermino.setCellValueFactory(new PropertyValueFactory<>("fechaTermino"));

        TableColumn<Object, LocalDate> colNacimiento =
                new TableColumn<>("Nacimiento");
        colNacimiento.setCellValueFactory(
                new PropertyValueFactory<>("fechaNacimiento"));

        TableColumn<Object, Integer> colApoderado = new TableColumn<>("ID Apoderado");
        colApoderado.setCellValueFactory(new PropertyValueFactory<>("idApoderado"));

        TableColumn<Object, Integer> colVehiculo = new TableColumn<>("ID Vehiculo");
        colVehiculo.setCellValueFactory(new PropertyValueFactory<>("idVehiculo"));

        tablaRegistros.getColumns().addAll(
                colID,
                colNombre,
                colApellido,
                colRut,
                colCurso,
                colFechaInicio,
                colFechaTermino,
                colNacimiento,
                colApoderado,
                colVehiculo
        );

        cargarEstudiantes();

    }

    public void configurarTablaVehiculos() {
        tablaRegistros.getColumns().clear();

        TableColumn<Object, Integer> colID = new TableColumn<> ("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Object, String> colPatente = new TableColumn<>("Patente");
        colPatente.setCellValueFactory(new PropertyValueFactory<>("patente"));

        TableColumn<Object, String> colModelo = new TableColumn<>("Modelo");
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));

        TableColumn<Object, String> colColor = new TableColumn<>("Color");
        colColor.setCellValueFactory(new PropertyValueFactory<>("color"));

        TableColumn<Object, LocalDate> colRevision = new TableColumn<>("Revision Técnica");
        colRevision.setCellValueFactory(new PropertyValueFactory<>("revisionTecnica"));

        TableColumn<Object, Integer> colCapacidad = new TableColumn<>("Capacidad");
        colCapacidad.setCellValueFactory(new PropertyValueFactory<>("capacidadEstudiantes"));

        tablaRegistros.getColumns().addAll(
                colID,
                colPatente,
                colModelo,
                colColor,
                colRevision,
                colCapacidad
        );

        cargarVehiculos();
    }

    public void configurarTablaTransportistas() {
        tablaRegistros.getColumns().clear();

        TableColumn<Object, Integer> colID = new TableColumn<> ("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Object, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Object, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Object, String> colRut = new TableColumn<>("Rut");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));

        TableColumn<Object, String> colDireccion = new TableColumn<>("Direccion");
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));

        TableColumn<Object, String> colTelefono = new TableColumn<>("Telefono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        TableColumn<Object, String> colLicencia = new TableColumn<>("Licencia");
        colLicencia.setCellValueFactory(new PropertyValueFactory<>("tipoLicencia"));

        TableColumn<Object, LocalDate> colVigencia = new TableColumn<>("Vigencia Licencia");
        colVigencia.setCellValueFactory(new PropertyValueFactory<>("vigenciaLicencia"));

        TableColumn<Object, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Object, Integer> colVehiculo = new TableColumn<>("ID Vehiculo");
        colVehiculo.setCellValueFactory(new PropertyValueFactory<>("idVehiculo"));

        tablaRegistros.getColumns().addAll(
                colID,
                colNombre,
                colApellido,
                colDireccion,
                colTelefono,
                colRut,
                colLicencia,
                colVigencia,
                colEmail,
                colVehiculo
        );

        cargarTransportistas();
    }

    public void configurarTablaApoderados() {
        tablaRegistros.getColumns().clear();

        TableColumn<Object, Integer> colID = new TableColumn<> ("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Object, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Object, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Object, String> colRut = new TableColumn<>("Rut");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));

        TableColumn<Object, String> colDireccion = new TableColumn<>("Direccion");
        colDireccion.setCellValueFactory(new PropertyValueFactory<>("direccion"));

        TableColumn<Object, String> colTelefono = new TableColumn<>("Telefono");
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));

        TableColumn<Object, String> colEmail = new TableColumn<>("Email");
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));


        tablaRegistros.getColumns().addAll(
                colID,
                colNombre,
                colApellido,
                colRut,
                colDireccion,
                colTelefono,
                colEmail
        );

        cargarApoderados();
    }

    // Mensaje de error con ventana

    private void mostrarError(String mensaje, Exception e) {
        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Error de persistencia");
        alerta.setHeaderText(mensaje);
        alerta.setContentText(e.getMessage());

        alerta.showAndWait();
    }

    //===========================
    // Metodos para Cargar
    //===========================

    private void cargarEstudiantes() {

        try {
            List<Estudiante> estudiantes = estudianteDAO.obtenerTodos();

            ObservableList<Object> datos =
                    FXCollections.observableArrayList();

            datos.addAll(estudiantes);

            tablaRegistros.setItems(datos);
        } catch (PersistenciaException e) {

            mostrarError("No se pudieron cargar los estudiantes", e);
        }
    }

    private void cargarVehiculos() {

        try {
            List<Vehiculo> vehiculos = vehiculoDAO.obtenerTodos();

            ObservableList<Object> datos =
                    FXCollections.observableArrayList();

            datos.addAll(vehiculos);

            tablaRegistros.setItems(datos);
        } catch (PersistenciaException e) {

            mostrarError("No se pudieron cargar los vehículos", e);
        }
    }

    private void cargarTransportistas() {

        try {
            List<Transportista> transportistas = transportistaDAO.obtenerTodos();

            ObservableList<Object> datos =
                    FXCollections.observableArrayList();

            datos.addAll(transportistas);

            tablaRegistros.setItems(datos);
        } catch (PersistenciaException e) {

            mostrarError("No se pudieron cargar los transportistas", e);
        }
    }

    private void cargarApoderados() {

        try {
            List<Apoderado> apoderados = apoderadoDAO.obtenerTodos();

            ObservableList<Object> datos =
                    FXCollections.observableArrayList();

            datos.addAll(apoderados);

            tablaRegistros.setItems(datos);
        } catch (PersistenciaException e) {

            mostrarError("No se pudieron cargar los apoderados", e);
        }
    }

    //=================================
    // Botones para mostrar tablas
    //=================================


    @FXML
    private void mostrarEstudiantes() {
        configurarTablaEstudiantes();
        cargarEstudiantes();
    }

    @FXML
    private void mostrarVehiculos() {
        configurarTablaVehiculos();
        cargarVehiculos();
    }

    @FXML
    private void mostrarTransportistas() {
        configurarTablaTransportistas();
        cargarTransportistas();
    }

    @FXML
    private void mostrarApoderados() {
        configurarTablaApoderados();
        cargarApoderados();
    }



    @FXML
    private void importar(ActionEvent event) {
        mostrarAlerta("Error", "La importación todavía no está implementada.");
    }

    @FXML
    private void exportar(ActionEvent event) {
        mostrarAlerta("Error","La exportación todavía no está implementada.");
    }

    public void cmbBusqueda(ActionEvent actionEvent) {
    }

    public void resumen(ActionEvent actionEvent) {
    }

    public void buscar(ActionEvent actionEvent) {
    }

    @FXML
    public void eliminarRegistro() {

        Object seleccionado = tablaRegistros.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Selección requerida",
                    "Debes seleccionar un registro para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Deseas eliminar este registro?");
        confirmacion.setContentText("Esta acción no se puede deshacer.");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) {
            return;
        }

        try {

            if (seleccionado instanceof Estudiante) {
                Estudiante estudiante = (Estudiante) seleccionado;
                estudianteDAO.eliminar(estudiante.getId());
                configurarTablaEstudiantes();

            } else if (seleccionado instanceof Transportista) {
                Transportista transportista = (Transportista) seleccionado;
                transportistaDAO.eliminar(transportista.getId());
                configurarTablaTransportistas();

            } else if (seleccionado instanceof Apoderado) {
                Apoderado apoderado = (Apoderado) seleccionado;
                apoderadoDAO.eliminar(apoderado.getId());
                configurarTablaApoderados();

            } else if (seleccionado instanceof Vehiculo) {
                Vehiculo vehiculo = (Vehiculo) seleccionado;
                vehiculoDAO.eliminar(vehiculo.getId());
                configurarTablaVehiculos();
            }

            mostrarAlerta("Eliminación exitosa",
                    "El registro fue eliminado correctamente.");

        } catch (PersistenciaException e) {
            mostrarError("No se pudo eliminar el registro", e);
        }
    }

    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }

    public void ejecutarBusqueda(ActionEvent actionEvent) {
    }
}
