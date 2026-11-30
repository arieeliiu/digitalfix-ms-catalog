package cl.digitalfix.catalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;
import cl.digitalfix.catalog.controller.TecnicoController;
import cl.digitalfix.catalog.entity.Tecnico;
import cl.digitalfix.catalog.repository.TecnicoRepository;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class TecnicosCatalogoTests {
    @Autowired TecnicoRepository repositorio;
    @Autowired TecnicoController controlador;

    @Test
    void listaTecnicosPersistidosActivosConCorreoYOrdenDeterminista() {
        repositorio.save(new Tecnico("t-02", "Beatriz", "beatriz@example.test", true));
        repositorio.save(new Tecnico("t-01", "Ana", "ana@example.test", true));
        repositorio.save(new Tecnico("t-03", "Inactivo", "inactivo@example.test", false));
        repositorio.flush();
        var respuesta = controlador.listar();
        assertEquals(2, respuesta.size());
        assertEquals("t-01", respuesta.getFirst().id());
        assertEquals("ana@example.test", respuesta.getFirst().email());
        assertEquals("t-02", respuesta.get(1).id());
    }
}
