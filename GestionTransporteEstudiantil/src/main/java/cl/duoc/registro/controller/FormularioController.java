package cl.duoc.registro.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;


public class FormularioController {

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

    //Inicializar formulario

    @FXML private void Initialize() {

        cmbSeleccionarTipoRegistro.getItems().addAll(
                "Vehiculo",
                "Apoderado",
                "Transportista",
                "Alumno"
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

            case "Alumno":
                configurarAlumno();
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

        mostrarCampo(1, "Nombre");
        mostrarCampo(2, "Apellido");
        mostrarCampo(3, "RUT");
        mostrarCampo(4, "Dirección");
        mostrarCampo(5, "Teléfono");
        mostrarCampo(5, "Correo electrónico");
    }

    private void configurarTransportista() {
        lblTituloConjunto1.setText("Informacion Personal");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        lblTituloConjunto1.setText("Informacion del transportísta");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        mostrarCampo(1, "Nombre");
        mostrarCampo(2, "Apellido");
        mostrarCampo(3, "RUT");
        mostrarCampo(4, "Dirección");
        mostrarCampo(5, "Teléfono");
        mostrarCampo(6, "Tipo de licencia");
        mostrarCampo(7, "Vigencia de la licencia");
        mostrarCampo(8, "Correo electrónico");
        mostrarCampo(9, "Vehículo asignado");
    }

    private void configurarAlumno() {
        lblTituloConjunto1.setText("Informacion Personal");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        lblTituloConjunto1.setText("Informacion del servicio");
        lblTituloConjunto1.setVisible(true);
        lblTituloConjunto1.setManaged(true);

        mostrarCampo(1, "Nombre");
        mostrarCampo(2, "Apellido");
        mostrarCampo(3, "RUT");
        mostrarCampo(4, "Dirección");
        mostrarCampo(5, "Teléfono");
        mostrarCampo(6, "Curso");
        mostrarCampo(7, "Fecha de nacimiento");
        mostrarCampo(8, "Fecha de inicio");
        mostrarCampo(9, "Fecha de término");
        mostrarCampo(10, "Apoderado");
        mostrarCampo(11, "Vehículo asignado");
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

    }
}
