package studentsrepo.datasource;

import java.util.ArrayList;
import java.util.List;
import studentsrepo.models.Repositorio;

public class RepositorioDatasource {
    private final List<Repositorio> proyectos = new ArrayList<>();

    public List<Repositorio> getProyectos() { return proyectos; }
    public void addProyecto(Repositorio proyecto) { proyectos.add(proyecto); }
    public Repositorio getProyecto(int index) { return proyectos.get(index); }
    public void removeProyecto(int index) { proyectos.remove(index); }
}


