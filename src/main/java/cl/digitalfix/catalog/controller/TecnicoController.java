package cl.digitalfix.catalog.controller;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.RequiredArgsConstructor;
import cl.digitalfix.catalog.repository.TecnicoRepository;

@RestController
@RequestMapping("/api/catalog/technicians")
@RequiredArgsConstructor
public class TecnicoController {
    private final TecnicoRepository repositorio;
    public record TecnicoResponse(String id, String nombre, String email) {}

    @GetMapping
    public List<TecnicoResponse> listar() {
        return repositorio.findByActivoTrueOrderByNombreAscIdAsc().stream()
                .map(t -> new TecnicoResponse(t.getId(), t.getNombre(), t.getEmail())).toList();
    }
}
