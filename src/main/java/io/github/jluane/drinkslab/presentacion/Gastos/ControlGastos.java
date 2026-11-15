package io.github.jluane.drinkslab.presentacion.Gastos;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.jluane.drinkslab.presentacion.LectorCodigoBarras;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class ControlGastos {
    // Vista que controla
    private final VistaGastos vista;
    // Controles con los que se comunica
    // ...
    // Servicios a los que llama
    // ...

    // Lector
    private final LectorCodigoBarras lectorCodigoBarras;

    @Autowired
    public ControlGastos(VistaGastos vista, LectorCodigoBarras lectorCodigoBarras){
        this.vista = vista;
        this.lectorCodigoBarras = lectorCodigoBarras;
    }

    @PostConstruct
    public void init(){
        vista.setControlGastos(this);
    }

    /**
     * Manda a la vista a traer el panel que se mostrará, en este caso, de Gastos
     * @return vista.cargaPanel() es el panel que regresa
     */
    public javafx.scene.Parent obtienePanel() {
        return vista.cargaPanel();
    }

    /**
     * Inicia o reinicia la HU reestableciendo los valores de todo como para una nueva venta
     */
    public void inicia(){
        
    }

    /**
     * Cierra al código de barras
     */
    @PreDestroy
    public void cerrarLector(){
        lectorCodigoBarras.detener();
    }

    /**
     * Cierra al lector desde una llamada externa
     */
    public void detenerLector() {
        lectorCodigoBarras.detener();
    }
}
