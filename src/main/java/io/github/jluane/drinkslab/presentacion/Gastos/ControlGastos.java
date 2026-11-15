package io.github.jluane.drinkslab.presentacion.Gastos;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import io.github.jluane.drinkslab.negocio.ServicioProducto;
import io.github.jluane.drinkslab.negocio.ServicioProveedor;
import io.github.jluane.drinkslab.negocio.modelo.Producto;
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
    private final ServicioProveedor servicioProveedor;
    private final ServicioProducto servicioProducto;

    // Lector
    private final LectorCodigoBarras lectorCodigoBarras;

    // Variables
    List<Producto> productos = new ArrayList<>();

    @Autowired
    public ControlGastos(VistaGastos vista, ServicioProveedor servicioProveedor, ServicioProducto servicioProducto, LectorCodigoBarras lectorCodigoBarras){
        this.vista = vista;
        this.servicioProveedor = servicioProveedor;
        this.servicioProducto = servicioProducto;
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
        vista.inicia();
        productos.clear();
    }

    /**
     * Se encarga de ir por los nombres de todos los proveedores y mandar a mostrarlos
     */
    public void traerProveedores(){
        List<String> nombres = servicioProveedor.obtenerNombres();
        vista.mostrarProveedores(nombres);
    }

    public void agregarProducto(String nombre){
        Producto producto = servicioProducto.recuperaProducto(nombre);
        if(producto == null){
            producto = new Producto();
        }
        
        productos.add(producto);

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
