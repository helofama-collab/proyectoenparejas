package app;
/**
 * CLASE PRINCIPAL DE PRUEBAS
 */
import restaurante.Pedido;
import restaurante.EstadoPedido;

public class Main {
    public static void main(String[] args) {
        // Test 1: Creación del pedido
        Pedido miPedido = new Pedido("Carlos DAM");

        // Test 2: Añadir 5 artículos (Límite máximo)
        miPedido.agregarArticulo("Hamburguesa", 1, 8.50);
        miPedido.agregarArticulo("Patatas", 2, 3.00);
        miPedido.agregarArticulo("Refresco", 2, 2.00);
        miPedido.agregarArticulo("Postre", 1, 4.50);
        miPedido.agregarArticulo("Café", 1, 1.20);
        
        // Test 3: Intentar añadir el 6º artículo (Debe fallar)
        //miPedido.agregarArticulo("Extra de Queso", 1, 1.00);

        // Test 4: Mostrar resumen y total
        miPedido.mostrarResumen();

        // Test 5: Flujo de estados correcto
        miPedido.cambiarEstado(EstadoPedido.LISTO_PARA_ENTREGAR);

        // Test 6: Intento de flujo incorrecto (Retroceder)
        // De LISTO_PARA_ENTREGAR a EN_PREPARACION -> Debe dar Error
        //miPedido.cambiarEstado(EstadoPedido.EN_PREPARACION);

        // Test 7: Entrega final
        miPedido.cambiarEstado(EstadoPedido.ENTREGADO);
    }
}