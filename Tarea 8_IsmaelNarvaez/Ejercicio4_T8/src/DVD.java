public class DVD extends MaterialBiblioteca {
    private int duracionMinutos;
    private String genero;
    private boolean tieneSubtitulos;

    public DVD(String codigo, String titulo, String autor, int anioPublicacion,
               int duracionMinutos, String genero, boolean tieneSubtitulos) {
        super(codigo, titulo, autor, anioPublicacion);
        if (duracionMinutos <= 0) throw new IllegalArgumentException("Duracion > 0");
        if (genero == null || genero.trim().isEmpty()) throw new IllegalArgumentException("Genero vacio");
        this.duracionMinutos = duracionMinutos;
        this.genero = genero;
        this.tieneSubtitulos = tieneSubtitulos;
    }

    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) {
        if (duracionMinutos <= 0) throw new IllegalArgumentException("Duracion > 0");
        this.duracionMinutos = duracionMinutos;
    }

    public String getGenero() { return genero; }
    public void setGenero(String genero) {
        if (genero == null || genero.trim().isEmpty()) throw new IllegalArgumentException("Genero vacio");
        this.genero = genero;
    }

    public boolean isTieneSubtitulos() { return tieneSubtitulos; }
    public void setTieneSubtitulos(boolean tieneSubtitulos) { this.tieneSubtitulos = tieneSubtitulos; }

    @Override
    public double calcularMultaPorRetraso(int diasRetraso) {
        if (diasRetraso < 0) throw new IllegalArgumentException("Dias retraso >= 0");
        return diasRetraso * 1.50;
    }

    // Sobrecarga: si es estreno, multa se duplica
    public double calcularMultaPorRetraso(int diasRetraso, boolean esEstreno) {
        double base = calcularMultaPorRetraso(diasRetraso);
        return esEstreno ? base * 2 : base;
    }

    @Override
    public int calcularTiempoMaximoPrestamo() {
        return 3;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | DVD Genero: %s | Dur: %dmin", genero, duracionMinutos);
    }
}
