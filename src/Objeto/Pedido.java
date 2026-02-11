package Objeto;


class Pedido {
    private static int contador_de_pedidos;

    private int idpedido;
    private String nombre_cliente;
    private elenum estado;
    private Articulos[] listado_de_articulos;
    private int contador_articulos;

    
    public Pedido(String nombre_cliente) {
        this.idpedido= ++ contador_de_pedidos;
        this.nombre_cliente=nombre_cliente;
        this.estado=elenum.EN_PREPARACION;
        this.listado_de_articulos= new Articulos[5];
        this.contador_articulos=0;
        }
    // Getters

    public int getidpedido() {
        return idpedido;
    }

    public String getnombre_cliente() {
        return nombre_cliente;
    }

    public elenum getestado(){
        return estado;
    }
}