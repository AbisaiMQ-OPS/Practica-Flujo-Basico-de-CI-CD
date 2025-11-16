package com.maquina;

public class MaquinaDeCafe {

    private Cafetera cafetera;
    private Vaso vasosPequeno;
    private Vaso vasosMediano;
    private Vaso vasosGrande;
    private Azucarero azucarero;

    // --- Getters y Setters (Necesarios por TestMaquinaDeCafe) ---

    public Cafetera getCafetera() {
        return cafetera;
    }

    public void setCafetera(Cafetera cafetera) {
        this.cafetera = cafetera;
    }

    public Vaso getVasosPequeno() {
        return vasosPequeno;
    }

    public void setVasosPequeno(Vaso vasosPequeno) {
        this.vasosPequeno = vasosPequeno;
    }

    // Asumimos que los tests usan los nombres exactos de los campos públicos o tienen getters similares
    public Vaso getVasosMediano() {
        return vasosMediano;
    }

    public void setVasosMediano(Vaso vasosMediano) {
        this.vasosMediano = vasosMediano;
    }

    public Vaso getVasosGrande() {
        return vasosGrande;
    }

    public void setVasosGrande(Vaso vasosGrande) {
        this.vasosGrande = vasosGrande;
    }

    public Azucarero getAzucarero() {
        return azucarero;
    }

    public void setAzucarero(Azucarero azucarero) {
        this.azucarero = azucarero;
    }

    // --- Lógica Principal de la Máquina ---

    //Devuelve el objeto Vaso correspondiente al tipo solicitado.

    public Vaso getTipoDeVaso(String tipo) {
        switch (tipo.toLowerCase()) {
            case "pequeno":
                return vasosPequeno;
            case "mediano":
                return vasosMediano;
            case "grande":
                return vasosGrande;
            default:
                return null; // O lanzar una excepción, para el mínimo, devolvemos null
        }
    }

    // Intenta servir un vaso de café y devuelve un mensaje de estado.

    public String getVasoDeCafe(Vaso vaso, int cantidadVasosRequeridos, int cantidadAzucarRequerida) {
        // 1. Validar Vasos (Usa la lógica de consumo implementada en Vaso.java)
        if (!vaso.hasVasos(cantidadVasosRequeridos)) {
            // Nota: La implementación de Vaso.hasVasos() consume el vaso si es exitoso.
            // Si llega aquí, significa que NO hay suficientes vasos.
            return "No hay Vasos";
        }

        // La cantidad de café requerida es la capacidad del vaso
        int cantidadCafeRequerida = vaso.getContenido();

        // 2. Validar Café
        if (!cafetera.hasCafe(cantidadCafeRequerida)) {
            // Si no hay café, tenemos que devolver el vaso que acabamos de "consumir"
            // Devolvemos el vaso, asumiendo que el constructor de Vaso permite la mutación.
            vaso.hasVasos(-cantidadVasosRequeridos);
            return "No hay Cafe";
        }

        // 3. Validar Azúcar
        if (cantidadAzucarRequerida > 0 && !azucarero.hasAzucar(cantidadAzucarRequerida)) {
            // Si no hay azúcar, también devolvemos el vaso consumido
            vaso.hasVasos(-cantidadVasosRequeridos);
            return "No hay Azucar";
        }

        // --- Dispensar (Consumir recursos) ---

        // 4. Dispensar Café
        cafetera.giveCafe(cantidadCafeRequerida);

        // 5. Dispensar Azúcar
        if (cantidadAzucarRequerida > 0) {
            azucarero.giveAzucar(cantidadAzucarRequerida);
        }

        // 6. Éxito
        return "Felicitaciones";
    }
}