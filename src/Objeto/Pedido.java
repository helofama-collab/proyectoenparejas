package restaurante;

public class Pedido {
    private static int contadorPedidos = 0; // Atributo estático para IDs únicos
    private int id;
    private String nombreCliente;
    private EstadoPedido estado;
    private Articulo[] listaArticulos;
    private int numArticulos;

    public Pedido(String nombreCliente) {

        if (nombreCliente == null) {
            throw new IllegalArgumentException("El nombre del cliente no puede estar vacío.");
        }

        this.id = ++contadorPedidos;
        this.nombreCliente = nombreCliente;
        this.estado = EstadoPedido.EN_PREPARACION;
        this.listaArticulos = new Articulo[5]; // Límite de 5 artículos
        this.numArticulos = 0;
    }

    // GETTERS 

    public int getId() { 
        return id; 
    }
    public String getNombreCliente() { 
        return nombreCliente; 
    }
    public EstadoPedido getEstado() { 
        return estado; 
    }
    public int getNumArticulos() { 
        return numArticulos; 
    }
}
    
