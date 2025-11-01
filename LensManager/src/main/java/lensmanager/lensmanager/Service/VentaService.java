package lensmanager.lensmanager.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lensmanager.lensmanager.Model.Venta;
import lensmanager.lensmanager.Repository.VentaRepository;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    public Venta registrarVenta(Venta venta) {
        venta.setSaldoRestante((venta.getPrecio() * venta.getCantidad()) - venta.getAbono());
        System.out.println("Cantidad recibida: " + venta.getCantidad());
        return ventaRepository.save(venta);
    }

    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    public Optional<Venta> obtenerVentaPorId(Long id) {
        return ventaRepository.findById(id);
    }

    public Venta actualizarAbono(Long id, Double nuevoAbono) {
        Venta venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        venta.setAbono(venta.getAbono() + nuevoAbono);
        venta.setSaldoRestante((venta.getPrecio() * venta.getCantidad()) - venta.getAbono());

        return ventaRepository.save(venta);
    }
    public void eliminarVenta(Long id) {
        ventaRepository.deleteById(id);
    }
}
