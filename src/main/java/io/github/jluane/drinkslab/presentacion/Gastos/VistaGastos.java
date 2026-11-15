package io.github.jluane.drinkslab.presentacion.Gastos;

import java.io.IOException;

import org.springframework.stereotype.Component;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

@Component
public class VistaGastos {
    // Controlador de esta vista
    private ControlGastos control;

    // Variables
    // ...

    // Componentes FXML
    // ...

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
        
    }
}
