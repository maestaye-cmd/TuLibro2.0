package cl.tulibro.model;
final class Validar {
    private Validar() {}
    static String texto(String v, String campo) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException("Complete el campo " + campo);
        return v.trim();
    }
    static String texto(String v, String campo, int largoMaximo) { // sobrecarga con largo máximo
        String limpio = texto(v, campo);
        if (limpio.length() > largoMaximo)
            throw new IllegalArgumentException("El campo " + campo + " admite máximo " + largoMaximo + " caracteres");
        return limpio;
    }
    static int rango(int v, int min, int max, String campo) {
        if (v < min || v > max) throw new IllegalArgumentException(campo + " debe estar entre " + min + " y " + max);
        return v;
    }
    static String opcion(String v, String[] lista, String campo) {
        if (v == null || v.isBlank()) throw new IllegalArgumentException("Seleccione " + campo);
        for (String o : lista) if (o.equals(v)) return v;
        throw new IllegalArgumentException("Valor no válido para " + campo);
    }
    static <T> T opcion(T v, String campo) {
        if (v == null) throw new IllegalArgumentException("Seleccione " + campo);
        return v;
    }
}
