package restaurante;

public class Articulo {
    
    private String nombre;
    private int cantidad;
    private double precioUnidad;

    public Articulo(String nombre, int cantidad, double precioUnidad) {
        setNombre(nombre);          // Reutilizamos el setter para validar
        setCantidad(cantidad);      // Reutilizamos el setter para validar
        setPrecioUnidad(precioUnidad); // Reutilizamos el setter para validar
    }

    public void setNombre(String nombre) {
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre del artículo no puede estar vacío.");
        }
        this.nombre = nombre;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser al menos 1.");
        }
        this.cantidad = cantidad;
    }

    public void setPrecioUnidad(double precioUnidad) {
        if (precioUnidad < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precioUnidad = precioUnidad;
    }

    // Getters para que la clase Pedido pueda leer los datos
    public String getNombre() {
        return nombre; 
    }
    public int getCantidad() { 
        return cantidad; 
    }
    public double getPrecioUnidad() { 
        return precioUnidad; 
    }
}

