package algoQuePedir.controller

import algoQuePedir.dto.toDeliveryDTO
import algoQuePedir.service.DeliveryDetalleService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping
@CrossOrigin(origins = ["*"])
class DelPedidoController(
    val deliveryDetalleService: DeliveryDetalleService
) {

    @GetMapping("/{id}/{nombreUsuario/{nombreLocal})
        fun getPedidoById (
            @PathVariable id : Int?, @RequestParam delivery: String, @PathVariable nombreUsuario: String, @PathVariable nombreLocal: String
        ): DeliveryPedidoDTO? {
            return deliveryDetalleService.getById(id, delivery, nombreUsuario, nombreLocal).toDeliveryDTO()
        }
}