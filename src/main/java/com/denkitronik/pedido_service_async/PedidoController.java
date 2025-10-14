package com.denkitronik.pedido_service_async;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @GetMapping("/crear")
    public String crearPedido() {
        return "El pedido está en proceso y se recibirá en cuanto llegue el mensaje asincrónico";
    }

    @GetMapping("/status")
    public String status() {
        return "Pedido-service async está funcionando correctamente";
    }
}