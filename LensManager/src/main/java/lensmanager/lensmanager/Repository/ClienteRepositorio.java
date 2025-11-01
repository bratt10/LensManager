package lensmanager.lensmanager.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import lensmanager.lensmanager.Model.Cliente;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

    
}
