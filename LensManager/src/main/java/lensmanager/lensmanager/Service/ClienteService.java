package lensmanager.lensmanager.Service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lensmanager.lensmanager.Model.Cliente;
import lensmanager.lensmanager.Repository.ClienteRepositorio;

@Service
public class ClienteService {
    @Autowired
    private ClienteRepositorio clienteRepo;

    public Cliente agregarCliente(Cliente c) {
        return clienteRepo.save(c);
    }

    public List<Cliente> obtenerTodos() {
        return clienteRepo.findAll();
    }

    public Cliente obtenerPorId(Long id) {
        return clienteRepo.findById(id).orElse(null);
    }

    public boolean existe(Long id) {
        return clienteRepo.existsById(id);
    }
    public Cliente actualizarCliente(Long id, Cliente datosActualizados) {
        Cliente clienteExistente = clienteRepo.findById(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
        clienteExistente.setNombre(datosActualizados.getNombre());
        clienteExistente.setTelefono(datosActualizados.getTelefono());
        clienteExistente.setEmail(datosActualizados.getEmail());
        clienteExistente.setDireccion(datosActualizados.getDireccion());
        return clienteRepo.save(clienteExistente);
    }
    public void eliminar(Long id) {
        clienteRepo.deleteById(id);
    }
}
