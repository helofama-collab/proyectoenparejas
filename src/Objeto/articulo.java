package Objeto;
class articulo {
    private String nombre_articulos;
    private int cantidad;
    private double precio_por_unidad;

    public articulo(String nombre_articulos, int cantidad, double precio_por_unidad) {
        this.nombre_articulos=nombre_articulos;
        this.cantidad=cantidad;
        this.precio_por_unidad=precio_por_unidad;
    }

    public String getnombre_articulos() {
        return nombre_articulos;
    }

    public int getcantidad() {
        return cantidad;
    }

    public double getprecio_por_unidad() {
        return precio_por_unidad;
    }


    public void setprecio(double precio_por_unidad) {
        if (precio_por_unidad > 0) {
            this.precio_por_unidad = precio_por_unidad;
        }
    }
}
