package studentsrepo.models;

public class Repositorio {
    private String titulo;
    private String descripcion;
    private String autor;
    private String estado; // "pendiente", "aprobado", "rechazado"

    public Repositorio(String titulo, String descripcion, String autor) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.autor = autor;
        this.estado = "pendiente";
    }

    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getAutor() { return autor; }
    public String getEstado() { return estado; }

    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setEstado(String estado) { this.estado = estado; }
}
