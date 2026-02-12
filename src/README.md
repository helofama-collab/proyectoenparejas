Sistema de Gestión de Pedidos - Restaurante 

Este proyecto consiste en una aplicación de consola desarrollada en Java para la gestión de pedidos en un restaurante. El objetivo principal es aplicar los conceptos de Programación Orientada a Objetos (POO), gestión de estados mediante enumerados y robustez mediante el manejo de excepciones.

Características Principales

Identificación Única: Generación automática de IDs de pedido mediante atributos estáticos.

Encapsulación: Protección de datos mediante modificadores de acceso private y acceso controlado por getters y setters.

Gestión de Estados: Implementación de un enum para controlar el flujo del pedido (EN_PREPARACION, LISTO_PARA_ENTREGAR, ENTREGADO).

Robustez: Validación de datos de entrada (precios, cantidades y nombres) y control de flujo de estados mediante Excepciones (IllegalArgumentException e IllegalStateException).

Lógica de Negocio: * Límite máximo de 5 artículos por pedido.

Cálculo automático del importe total.

Protección contra el retroceso de estados (un pedido entregado no puede volver a preparación).

Estructura del Proyecto

El código está organizado en el paquete restaurante para seguir las buenas prácticas de arquitectura:

Articulo.java: Clase que representa los productos (nombre, cantidad, precio).

Pedido.java: Clase principal que contiene la lógica de gestión y el array de artículos.

EstadoPedido.java: Enumerado con los estados del ciclo de vida del pedido.

Main.java: Clase de prueba que simula el uso del sistema y captura excepciones.

El metodo de ejecucion a través de terminal sera mediante 'C:\Program Files\Java\jdk-25\bin\java.exe' '--enable-preview' '-XX:+ShowCodeDetailsInExceptionMessages' '-cp' 'E:\Segundo Trimestre\PRO\Act4.Final\Ordenado\bin' 'app.Main' 

