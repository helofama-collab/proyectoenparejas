public class PedidoRestaurante {

    public void agregarArticulo(String nombre, int cantidad, double precio) {
       
        if (this.contadorArticulos < 5) {
            
            this.listaArticulos[contadorArticulos] = new Articulo(nombre, cantidad, precio);
            this.contadorArticulos++;
            System.out.println("Artículo '" + nombre + "' añadido correctamente.");
        } else {
            
            System.out.println("Error: No se pueden agregar más de 5 artículos al pedido.");
        }
    }


   
    public double calcularTotal() {
        double total = 0;
       
        for (int i = 0; i < contadorArticulos; i++) {
            total += (listaArticulos[i].getPrecio() * listaArticulos[i].getCantidad());
        }
        return total;
    }

   
    public void cambiarEstado(EstadoPedido nuevoEstado) {
        boolean cambioValido = false;

        
        if (this.estado == EstadoPedido.EN_PREPARACION &&
                (nuevoEstado == EstadoPedido.LISTO_PARA_ENTREGAR || nuevoEstado == EstadoPedido.ENTREGADO)) {
            cambioValido = true;
        } else if (this.estado == EstadoPedido.LISTO_PARA_ENTREGAR && nuevoEstado == EstadoPedido.ENTREGADO) {
            cambioValido = true;
        }

        if (cambioValido) {
            this.estado = nuevoEstado;
            System.out.println("Estado actualizado a: " + this.estado);
        } else {
            System.out.println("Error: No se puede cambiar de " + this.estado + " a " + nuevoEstado);
        }
    }

  
    public void mostrarResumen() {
        System.out.println("-------------------------------------------");
        System.out.println("RESUMEN DE PEDIDO #" + this.id);
        System.out.println("Cliente: " + this.nombreCliente);
        System.out.println("Estado actual: " + this.estado);
        System.out.println("Artículos:");

        for (int i = 0; i < contadorArticulos; i++) {
            System.out.println("- " + listaArticulos[i].getNombre() +
                    " (x" + listaArticulos[i].getCantidad() + "): " +
                    listaArticulos[i].getPrecio() + "€/ud");
        }

        System.out.println("TOTAL A PAGAR: " + calcularTotal() + "€");
        System.out.println("-------------------------------------------");
    }
}
