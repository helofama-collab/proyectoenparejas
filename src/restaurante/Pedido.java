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

    // --- TUS MÉTODOS DE GESTIÓN ---

    public void agregarArticulo(String nombre, int cantidad, double precio) {
        if (this.numArticulos >= 5) {
            // Error de estado: el objeto no admite más artículos
            throw new IllegalStateException("Capacidad máxima del pedido alcanzada (5 artículos).");
        }
        this.listaArticulos[numArticulos] = new Articulo(nombre, cantidad, precio);
        this.numArticulos++;
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < numArticulos; i++) {
            total += (listaArticulos[i].getPrecioUnidad() * listaArticulos[i].getCantidad());
        }
        return total;
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {
        boolean esValido = false;

        // Lógica de no retroceso
        if (this.estado == EstadoPedido.EN_PREPARACION && 
           (nuevoEstado == EstadoPedido.LISTO_PARA_ENTREGAR || nuevoEstado == EstadoPedido.ENTREGADO)) {
            esValido = true;
        } else if (this.estado == EstadoPedido.LISTO_PARA_ENTREGAR && nuevoEstado == EstadoPedido.ENTREGADO) {
            esValido = true;
        }

        if (!esValido) {
            // Lanzamos excepción si el flujo de trabajo es incorrecto
            throw new IllegalStateException("Transición de estado no permitida: de " + this.estado + " a " + nuevoEstado);
        }
        this.estado = nuevoEstado;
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

    public void mostrarResumen() {
        System.out.println("\n========================================");
        System.out.println("PEDIDO #" + id + " - CLIENTE: " + nombreCliente);
        System.out.println("ESTADO: " + estado);
        System.out.println("----------------------------------------");
        for (int i = 0; i < numArticulos; i++) {
            Articulo a = listaArticulos[i];
            System.out.printf("- %s (x%d): %.2f\n", a.getNombre(), a.getCantidad(), a.getPrecioUnidad());
        }
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL A PAGAR: %.2f\n", calcularTotal());
        System.out.println("========================================\n");
    }
}
    
