public class Revista extends MaterialBiblioteca {
    private int numeroEdicion;
    private String mesPublicacion;
    private boolean esEspecializada;

    public Revista(String codigo, String titulo, String autor, int anioPublicacion,
                   int numeroEdicion, String mesPublicacion, boolean esEspecializada) {
        super(codigo, titulo, autor, anioPublicacion);
        if (numeroEdicion <= 0) throw new IllegalArgumentException("Edicion > 0");
        if (mesPublicacion == null || mesPublicacion.trim().isEmpty()) throw new IllegalArgumentException("Mes vacio");
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
        this.esEspecializada = esEspecializada;
    }

    public int getNumeroEdicion() { return numeroEdicion; }
    public void setNumeroEdicion(int numeroEdicion) {
        if (numeroEdicion <= 0) throw new IllegalArgumentException("Edicion > 0");
        this.numeroEdicion = numeroEdicion;
    }

    public String getMesPublicacion() { return mesPublicacion; }
    public void setMesPublicacion(String mesPublicacion) {
        if (mesPublicacion == null || mesPublicacion.trim().isEmpty()) throw new IllegalArgumentException("Mes vacio");
        this.mesPublicacion = mesPublicacion;
    }

    public boolean isEsEspecializada() { return esEspecializada; }
    public void setEsEspecializada(boolean esEspecializada) { this.esEspecializada = esEspecializada; }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) throw new IllegalArgumentException("Dias retraso >= 0");
        return diasRetraso * (esEspecializada ? 2.00 : 0.75);
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return esEspecializada ? 5 : 7;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Revista Ed: %d | Mes: %s", numeroEdicion, mesPublicacion);
    }
}
