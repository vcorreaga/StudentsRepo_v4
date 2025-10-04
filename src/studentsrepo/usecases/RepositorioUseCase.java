package studentsrepo.usecases;

import java.util.List;
import studentsrepo.models.Repositorio;
import studentsrepo.repositories.RepositorioRepository;

public class RepositorioUseCase {
    private final RepositorioRepository repository;

    public RepositorioUseCase() {
        this.repository = new RepositorioRepository();
    }

    // Estudiante propone proyecto (queda "pendiente")
    public void crearProyecto(String titulo, String descripcion, String autor) {
        Repositorio nuevo = new Repositorio(titulo, descripcion, autor);
        repository.guardarProyecto(nuevo);
        System.out.println("✅ Proyecto enviado a revisión.");
    }

    // Admin gestiona estado
    public void aprobarProyecto(int index) {
        Repositorio p = repository.obtenerPorIndex(index);
        p.setEstado("aprobado");
        System.out.println("✅ Proyecto aprobado.");
    }

    public void rechazarProyecto(int index) {
        Repositorio p = repository.obtenerPorIndex(index);
        p.setEstado("rechazado");
        System.out.println("❌ Proyecto rechazado.");
    }

    // Listados
    public void listarProyectos() {
        List<Repositorio> lista = repository.obtenerTodos();
        if (lista.isEmpty()) {
            System.out.println("No hay proyectos.");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            Repositorio p = lista.get(i);
            System.out.println(i + ". " + p.getTitulo() + " | " + p.getAutor() + " | Estado: " + p.getEstado());
        }
    }

    public void listarAprobados() {
        List<Repositorio> lista = repository.obtenerTodos();
        boolean hay = false;
        for (Repositorio p : lista) {
            if ("aprobado".equals(p.getEstado())) {
                System.out.println("📘 " + p.getTitulo() + " | Autor: " + p.getAutor());
                hay = true;
            }
        }
        if (!hay) System.out.println("No hay proyectos aprobados.");
    }
}
