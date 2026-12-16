package cl.duoc.registro.controller;

import cl.duoc.registro.App;
import cl.duoc.registro.model.*;
import cl.duoc.registro.dao.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.time.LocalDate;
import java.util.List;

public class MainController {

    @FXML
    private TableView<Object> tablaRegistros;

    @FXML
    private ComboBox<String> cmbBusqueda;

    // Cambios de Vista


    //





    //================================
    // Configuracion de tablas
    //================================

    private final EstudianteDAO estudianteDAO = new EstudianteDAOMySQL();
    private final VehiculoDAO vehiculoDAO = new VehiculoDAOMySQL();
    private final TransportistaDAO transportistaDAO = new TransportistaDAOMySQL();
    private final ApoderadoDAO apoderadoDAO = new ApoderadoDAOMySQL();

    @FXML
    private Button btnEditarRegistro;

    private void configurarTablaAlumnos() {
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

        TableColumn<Object, LocalDate> colNacimiento =
                new TableColumn<>("Nacimiento");
        colNacimiento.setCellValueFactory(
                new PropertyValueFactory<>("fechaNacimiento"));

        tablaRegistros.getColumns().addAll(
                colID,
                colNombre,
                colApellido,
                colRut,
                colCurso,
                colNacimiento
        );

    }

    private void configurarTablaVehiculos() {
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
        colRevision.setCellValueFactory(new PropertyValueFactory<>("revisonTecnica"));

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
    }

    private void configurarTablaTransportistas() {
        tablaRegistros.getColumns().clear();

        TableColumn<Object, Integer> colID = new TableColumn<> ("ID");
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Object, String> colNombre = new TableColumn<>("Nombre");
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));

        TableColumn<Object, String> colApellido = new TableColumn<>("Apellido");
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));

        TableColumn<Object, String> colRut = new TableColumn<>("Rut");
        colRut.setCellValueFactory(new PropertyValueFactory<>("rut"));

        TableColumn<Object, String> colLicencia = new TableColumn<>("Licencia");
        colLicencia.setCellValueFactory(new PropertyValueFactory<>("licencia"));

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
                colRut,
                colLicencia,
                colVigencia,
                colEmail,
                colVehiculo
        );
    }

    private void configurarTablaApoderados() {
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

    private void cargarAlumnos() {

        try {
            List<Estudiante> estudiantes = estudianteDAO.obtenerTodos();

            ObservableList<Object> datos =
                    FXCollections.observableArrayList();

            datos.addAll(estudiantes);

            tablaRegistros.setItems(datos);
        } catch (PersistenciaException e) {

            mostrarError("No se pudieron cargar los alumnos", e);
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
    private void mostrarAlumnos() {
        configurarTablaAlumnos();
        cargarAlumnos();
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

    public void editarRegistro(ActionEvent actionEvent) {
    }

    public void nuevoRegistro(ActionEvent actionEvent) {
    }

    public void importar(ActionEvent actionEvent) {
    }

    public void exportar(ActionEvent actionEvent) {
    }

    public void cmbBusqueda(ActionEvent actionEvent) {
    }

    public void resumen(ActionEvent actionEvent) {
    }

    public void buscar(ActionEvent actionEvent) {
    }

    public void eliminarRegistro() {}
}
