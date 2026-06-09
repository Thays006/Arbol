public class Jugador {
    private int codigo;
    private String nombre;
    private float valor;
    private String posicion;

    public Jugador(int codigo, String nombre, float valor, String posicion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.valor = valor;
        this.posicion = posicion;
    }

    public int getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return "Jugador " +
                "codigo: " + codigo +
                ", nombre='" + nombre +
                ", valor=" + valor +
                ", posicion='" + posicion +
                '\n';
    }
}
