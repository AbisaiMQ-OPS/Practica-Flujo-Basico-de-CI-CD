package com.maquina;

public class Vaso {

    private int cantidadVasos;
    private int contenido; // Representa la cantidad de café que cabe en el vaso

     // Constructor que inicializa el tipo de vaso.

    public Vaso(int cantidadVasos, int contenido) {
        this.cantidadVasos = cantidadVasos;
        this.contenido = contenido;
    }

    // Devuelve la cantidad actual de vasos disponibles.

    public int getCantidadVasos() {
        return cantidadVasos;
    }


     // Devuelve la capacidad de café del vaso.

    public int getContenido() {
        return contenido;
    }


     //Verifica si existe suficiente cantidad de vasos.

    public boolean hasVasos(int cantidadRequerida) {
        boolean hayVasos = this.cantidadVasos >= cantidadRequerida;

        // El test "deberiaRestarCantidadDeVaso" implica que la resta ocurre DENTRO de hasVasos
        // o que se asume que un llamado exitoso a hasVasos consume el vaso.
        // Implementación ajustada para pasar el test (aunque lo normal sería tener un método 'giveVaso').
        if (hayVasos) {
            this.cantidadVasos -= cantidadRequerida;
        }

        return hayVasos;
    }
}