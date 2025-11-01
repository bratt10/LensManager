package lensmanager.lensmanager.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lensmanager.lensmanager.Model.Cliente;
import lensmanager.lensmanager.Service.ClienteService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ResponseEntity<?> agregarCliente(@RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.agregarCliente(cliente));
    }

    @GetMapping
    public List<Cliente> listarClientes() {
        return clienteService.obtenerTodos();
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCliente(@PathVariable Long id, @RequestBody Cliente datosActualizados) {
        if (!clienteService.existe(id)) {
            return ResponseEntity.notFound().build();
        }
        Cliente clienteActualizado = clienteService.actualizarCliente(id, datosActualizados);
        return ResponseEntity.ok(clienteActualizado);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerCliente(@PathVariable Long id) {
        Cliente c = clienteService.obtenerPorId(id);
        return (c != null) ? ResponseEntity.ok(c) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        if (!clienteService.existe(id)) return ResponseEntity.notFound().build();
        clienteService.eliminar(id);
        return ResponseEntity.ok("Cliente eliminado correctamente");
    }
}
