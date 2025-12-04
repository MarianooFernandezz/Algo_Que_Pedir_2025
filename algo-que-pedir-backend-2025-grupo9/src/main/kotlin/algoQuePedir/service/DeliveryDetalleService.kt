package algoQuePedir.service

import algoQuePedir.errors.BusinessException
import algoQuePedir.domain.repoUsuario
import algoQuePedir.domain.repoLocal
import algoQuePedir.domain.Pedido
import algoQuePedir.domain.repoDelivery
import org.springframework.stereotype.Service

@Service
class DeliveryDetalleService(val repository: repoDelivery, val repoLocal: repoLocal, val repoUsuario: repoUsuario) {

    fun getById(id: Int?, delivery: String, usuario: String, nombreLocal: String): Pedido {
        if (id == null) {
            throw BusinessException("ID de Pedido no encontrado")
        }

        val encontrarDelivery = repository.buscar(delivery)
        val encontrarUsuario = repoUsuario.buscar(usuario)
        val encontrarLocal = repoLocal.buscar(nombreLocal)

        val listaPedidosDelivey = encontrarDelivery.first().listaPedidos


        val pedidoPorID = listaPedidosDelivey.find { it.id == id && it.local.nombreLocal == nombreLocal }

        if (pedidoPorID == null) {
            throw BusinessException("Pedido con ID: $id no encontrado para el delivery $delivery")
        }

        return pedidoPorID
    }
}