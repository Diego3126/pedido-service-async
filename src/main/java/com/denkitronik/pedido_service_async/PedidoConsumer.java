package com.denkitronik.pedido_service_async;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PedidoConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void recibirListaProductos(List<ProductoDTO> productos) {
        System.out.println("=== PEDIDO RECIBIDO ===");
        System.out.println("Cantidad de productos: " + productos.size());
        productos.forEach(producto ->
                System.out.println(" - " + producto.getNombre() + ": $" + producto.getPrecio())
        );
        System.out.println("Total productos: " + productos.size());
        System.out.println("=======================");
    }
}