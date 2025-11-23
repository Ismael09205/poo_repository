public class Libro extends MaterialBiblioteca {
    private int numPaginas;
    private String editorial;
    private boolean esDigital;

    public Libro(String codigo, String titulo, String autor, int anioPublicacion,
                 int numPaginas, String editorial, boolean esDigital) {
        super(codigo, titulo, autor, anioPublicacion);
        if (numPaginas <= 0) throw new IllegalArgumentException("Paginas > 0");
        if (editorial == null || editorial.trim().isEmpty()) throw new IllegalArgumentException("Editorial vacia");
        this.numPaginas = numPaginas;
        this.editorial = editorial;
        this.esDigital = esDigital;
    }

    public int getNumPaginas() { return numPaginas; }
    public void setNumPaginas(int numPaginas) {
        if (numPaginas <= 0) throw new IllegalArgumentException("Paginas > 0");
        this.numPaginas = numPaginas;
    }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) {
        if (editorial == null || editorial.trim().isEmpty()) throw new IllegalArgumentException("Editorial vacia");
        this.editorial = editorial;
    }

    public boolean isEsDigital() { return esDigital; }
    public void setEsDigital(boolean esDigital) { this.esDigital = esDigital; }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) throw new IllegalArgumentException("Dias retraso >= 0");
        return diasRetraso * (esDigital ? 0.50 : 1.00);
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return esDigital ? 7 : 15;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Libro Editorial: %s | Digital: %b", editorial, esDigital);
    }
}
