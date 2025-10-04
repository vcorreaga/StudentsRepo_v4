package studentsrepo.repositories;

import java.util.List;
import studentsrepo.models.Repositorio;
import studentsrepo.datasource.RepositorioDatasource;

public class RepositorioRepository {
    private final RepositorioDatasource datasource;

    public RepositorioRepository() {
        this.datasource = new RepositorioDatasource();
    }

    public void guardarProyecto(Repositorio proyecto) { datasource.addProyecto(proyecto); }
    public List<Repositorio> obtenerTodos() { return datasource.getProyectos(); }
    public Repositorio obtenerPorIndex(int index) { return datasource.getProyecto(index); }
    public void eliminar(int index) { datasource.removeProyecto(index); }
}


