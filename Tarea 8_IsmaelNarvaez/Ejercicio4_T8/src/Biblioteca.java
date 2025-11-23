import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<MaterialBiblioteca> catalogo;
    private String nombre;

    public Biblioteca(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre vacio");
        this.nombre = nombre;
        this.catalogo = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre vacio");
        this.nombre = nombre;
    }

    public List<MaterialBiblioteca> getCatalogo() {
        return new ArrayList<>(catalogo);
    }

    public static void validarCodigo(String codigo) throws CodigoInvalidoException {
        if (codigo == null) throw new CodigoInvalidoException("Codigo nulo");
        if (!codigo.matches("^(LIB|REV|DVD)-\\d{3}$")) {
            throw new CodigoInvalidoException("Codigo invalido: " + codigo);
        }
    }

    public static String generarCodigoAleatorio(String tipo) {
        int n = 100 + (int)(Math.random() * 900);
        return tipo.toUpperCase() + "-" + n;
    }

    public void agregarMaterial(MaterialBiblioteca m) throws CodigoInvalidoException {
        if (m == null) throw new NullPointerException("Material null");
        validarCodigo(m.getCodigo());
        catalogo.add(m);
    }

    public MaterialBiblioteca buscarMaterial(String codigo) {
        for (MaterialBiblioteca m : catalogo) {
            if (m.getCodigo().equals(codigo)) return m;
        }
        throw new MaterialNoEncontradoException("Material no encontrado: " + codigo);
    }

    public void prestarMaterial(String codigo) {
        MaterialBiblioteca m = buscarMaterial(codigo);
        if (m.isEstaPrestado()) throw new MaterialNoDisponibleException("Material ya prestado");
        m.prestar();
    }

    public double devolverMaterial(String codigo, int diasRetraso) {
        if (diasRetraso < 0) throw new IllegalArgumentException("Dias de retraso >= 0");
        MaterialBiblioteca m = buscarMaterial(codigo);
        double multa = m.calcularMultaPorRetraso(diasRetraso);
        m.devolver();
        return multa;
    }

    public void listarMaterialesDisponibles() {
        for (MaterialBiblioteca m : catalogo) {
            if (!m.isEstaPrestado()) System.out.println(m);
        }
    }

    // selection sort por anio ascendente
    public void ordenarPorAnio() {
        int n = catalogo.size();
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (catalogo.get(j).getAnioPublicacion() < catalogo.get(minIdx).getAnioPublicacion()) {
                    minIdx = j;
                }
            }
            MaterialBiblioteca tmp = catalogo.get(minIdx);
            catalogo.set(minIdx, catalogo.get(i));
            catalogo.set(i, tmp);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Biblioteca: ").append(nombre).append("\n");
        for (MaterialBiblioteca m : catalogo) sb.append(m).append("\n");
        return sb.toString();
    }
}
