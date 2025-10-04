package studentsrepo.controllers;

import studentsrepo.usecases.RepositorioUseCase;

public class RepositorioController {
    private final RepositorioUseCase useCase;

    public RepositorioController() {
        this.useCase = new RepositorioUseCase();
    }

    public void crearProyecto(String titulo, String descripcion, String autor) {
        useCase.crearProyecto(titulo, descripcion, autor);
    }

    public void aprobar(int index) { useCase.aprobarProyecto(index); }
    public void rechazar(int index) { useCase.rechazarProyecto(index); }
    public void listarTodos() { useCase.listarProyectos(); }
    public void listarAprobados() { useCase.listarAprobados(); }
}
