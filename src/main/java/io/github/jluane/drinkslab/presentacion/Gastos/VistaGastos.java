package io.github.jluane.drinkslab.presentacion.Gastos;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Component;

import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.util.Duration;

@Component
public class VistaGastos {
    // Controlador de esta vista
    private ControlGastos control;

    // Variables
    private PauseTransition temporizadorAviso; // Variable para temporizador del aviso

    // Componentes FXML
    @FXML private TextField monto;
    @FXML private ComboBox<String> proveedor;
    @FXML private TextField motivo;
    @FXML private TextField txtBusqueda;
    @FXML private Label lblAviso;

    // Constructor
    public VistaGastos(){}

    /**
     * Se da el control que controlará a este panel
     * @param control Es específicamente el control que tendrá
     */
    public void setControlGastos(ControlGastos control){
        this.control = control;
    }

    /**
     * Inicialización cuando se crea la vista
     */
    @FXML
    public void initialize(){
        // Ata la propiedad "managed" a la propiedad "visible" del aviso
        lblAviso.managedProperty().bind(lblAviso.visibleProperty());
    
        // Configuración del temporizador
        temporizadorAviso = new PauseTransition(Duration.seconds(5));
        temporizadorAviso.setOnFinished(evento -> {
            lblAviso.setVisible(false); // Al ocultarse, el bind automáticamente quita el espacio
            lblAviso.setDisable(true);
        });
    }

    /**
     * Carga el FXML y devuelve el panel visual listo
     */
    public Parent cargaPanel() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/ventana-gastos.fxml"));
            loader.setController(this);
            return loader.load();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Inicializa cada que se llega a esta pantalla para tener todo reiniciado
     */
    public void inicia(){
        control.traerProveedores(); // Coloca a todos los proveedores en el combo box correspondiente
        
        monto.setText(null);
        proveedor.setValue(null);
        motivo.setText(null);
        txtBusqueda.setText(null);

        lblAviso.setVisible(false);
        lblAviso.setDisable(true);
        monto.requestFocus();
    }

    /**
     * Va a control para traer a los proveedores existentes y poder asignarselos al comboBox encargado
     */
    public void mostrarProveedores(List<String> nombres){
        proveedor.setItems(FXCollections.observableArrayList(nombres));
    }

    /**
     * Método encargado de revisar que las entradas sean correctas
     * @return Regresa true si todo es correcto, false si algún field no cumple con lo esperado
     */
    private boolean validarDatos(){
        String monto = this.monto.getText();

        try{
            BigDecimal valor = new BigDecimal(monto);
            if(valor.compareTo(BigDecimal.ZERO)>0)
                return true;
            else
                return false;
        }catch(Exception e){
            return false;
        }
    }

    /**
	 * Método encargado de mostrar la alerta de que no se escribieron bien algunos datos
	 */
	public void mostrarAlerta(){
        lblAviso.setVisible(true);
        lblAviso.setDisable(false);
        monto.setText(null);
		
        temporizadorAviso.playFromStart();
	}

    @FXML 
    public void onActionRegistrar(){
        if(!validarDatos()){
            mostrarAlerta();
            return;
        }
        // Se registra
    }
    @FXML
    public void onActionLimpiar(){
        inicia();
    }
}
