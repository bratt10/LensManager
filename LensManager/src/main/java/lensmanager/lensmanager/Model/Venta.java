package lensmanager.lensmanager.Model;

import java.time.LocalDateTime;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Table(name = "ventas")
@Data
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @NotBlank(message = "El código del producto no puede estar vacío")
    private String codigoProducto;

    @NotNull(message = "El precio es obligatorio")
    private Double precio;

    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidad;

    @NotNull(message = "El abono es obligatorio")
    private Double abono;

    private Double saldoRestante;

    private LocalDateTime fecha = LocalDateTime.now();

    @PrePersist
    @PreUpdate
    public void calcularSaldo() {
        this.saldoRestante = (precio * cantidad) - abono;
    }
}
