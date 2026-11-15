package io.github.jluane.drinkslab.presentacion.Gastos;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Component;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

@Component
public class VistaGastos {
    // Controlador de esta vista
    private ControlGastos control;

    // Variables
    // ...

    // Componentes FXML
    @FXML private TextField monto;
    @FXML private ComboBox<String> proveedor;
    @FXML private TextField motivo;
    @FXML private TextField txtBusqueda;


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
     * Inicialización cuadno se crea la vista
     */
    @FXML
    public void initialize(){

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
    }

    /**
     * Va a control para traer a los proveedores existentes y poder asignarselos al comboBox encargado
     */
    public void mostrarProveedores(List<String> nombres){
        proveedor.setItems(FXCollections.observableArrayList(nombres));
    }
}
