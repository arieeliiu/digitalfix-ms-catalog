package cl.digitalfix.catalog.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import cl.digitalfix.catalog.entity.Tecnico;

public interface TecnicoRepository extends JpaRepository<Tecnico, String> {
    List<Tecnico> findByActivoTrueOrderByNombreAscIdAsc();
}
