public abstract class MaterialBiblioteca {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean estaPrestado;

    public MaterialBiblioteca(String codigo, String titulo, String autor, int anioPublicacion) {
        if (codigo == null || codigo.trim().isEmpty()) throw new IllegalArgumentException("Codigo vacio");
        if (titulo == null || titulo.trim().isEmpty()) throw new IllegalArgumentException("Titulo vacio");
        if (autor == null || autor.trim().isEmpty()) throw new IllegalArgumentException("Autor vacio");
        if (anioPublicacion < 1000 || anioPublicacion > 2025) throw new IllegalArgumentException("Anio fuera de rango");
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.estaPrestado = false;
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) throw new IllegalArgumentException("Codigo vacio");
        this.codigo = codigo;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) throw new IllegalArgumentException("Titulo vacio");
        this.titulo = titulo;
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) {
        if (autor == null || autor.trim().isEmpty()) throw new IllegalArgumentException("Autor vacio");
        this.autor = autor;
    }

    public int getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(int anioPublicacion) {
        if (anioPublicacion < 1000 || anioPublicacion > 2025) throw new IllegalArgumentException("Anio fuera de rango");
        this.anioPublicacion = anioPublicacion;
    }

    public boolean isEstaPrestado() { return estaPrestado; }
    public void setEstaPrestado(boolean estaPrestado) { this.estaPrestado = estaPrestado; }

    public abstract double calcularMultaPorRetraso(int diasRetraso);
    public abstract int calcularTiempoMaximoPrestamo();

    public void prestar() {
        if (estaPrestado) throw new MaterialNoDisponibleException("Material ya esta prestado");
        estaPrestado = true;
    }

    public void devolver() {
        estaPrestado = false;
    }

    @Override
    public String toString() {
        return String.format("%s - %s (%d) Prestado: %b", codigo, titulo, anioPublicacion, estaPrestado);
    }
}
