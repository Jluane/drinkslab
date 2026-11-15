package io.github.jluane.drinkslab.presentacion.Gastos;

import org.springframework.stereotype.Component;

import io.github.jluane.drinkslab.negocio.modelo.Producto;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

@Component
public class ItemProductoGasto {
    // Controlador
    private ControlGastos control;

    // Elementos FXML
    @FXML private Label nombre, codigo, precioAnterior;
    @FXML private TextField cantidad, precioNuevo;

    // Variables
    // ...

    // Constructor
    public ItemProductoGasto(){}

    /**
     * Inicialización de la tarjeta
     */
    @FXML
    public void initialize() {
    }

    /**
     * Se da el control que controlará a esta tarjeta
     * @param control Es específicamente el control que tendrá
     */
    public void setControlGastos(ControlGastos control){
        this.control = control;
    }

    /**
     * Método encargado de pintar los datos de acuerdo al producto del que se encarga este ítem
     * @param producto Es el producto del que se sacan los datos
     */
    public void configurarDatos(Producto producto){
        nombre.setText(producto.getNombre());
        codigo.setText(producto.getGTIN());
        codigo.setText("Sin cambios ($"+producto.getPrecioUnitario()+")");
        cantidad.setText("1");
    }
}
