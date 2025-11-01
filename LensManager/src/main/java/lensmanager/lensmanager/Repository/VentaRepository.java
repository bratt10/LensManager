package lensmanager.lensmanager.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import lensmanager.lensmanager.Model.Venta;

public interface VentaRepository extends JpaRepository<Venta, Long> {
    List<Venta> findByClienteId(Long clienteId);
}
