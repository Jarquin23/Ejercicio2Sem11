package org.example.HistorialNavegacion.modelo;

import javax.persistence.*;
import javax.persistence.*;
import org.openxava.annotations.*;
import java.util.*;
@Entity

public class Historial {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 2000)
    private String resultado;

    @Column(length = 100)
    private String nuevaPag;

    private transient Deque<String> historial = new LinkedList<>();
    private transient Deque<String> historialForward = new LinkedList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

    public String getNuevaPag() {
        return nuevaPag;
    }

    public void setNuevaPag(String nuevaPag) {
        this.nuevaPag = nuevaPag;
    }

    @Action("Visitar página")
    public void visitarPagina() {
        if (nuevaPag == null || nuevaPag.trim().isEmpty())
        {return;}

        historial.addLast(nuevaPag);
        historialForward.clear();

        nuevaPag = "";

        actualizar();
    }
    @Action("retroceder")
    public void retroceder() {
        if (historial.size() <= 1)
        {    return;    }
        String paginaActual = historial.removeLast();
        historialForward.addFirst(paginaActual);

        actualizar();
    }

    @Action("avanzar")
    public void avanzar() {
        if (historialForward.isEmpty())
        {return;}
        String sigPag = historialForward.removeFirst();
        historial.addLast(sigPag);

        actualizar();
    }

    @Action("ejecutar")
    public void ejecutar() {
        historial= new LinkedList<>(historialForward);
        historialForward = new LinkedList<>();

        StringBuilder sb = new StringBuilder();
        sb.append("== SIMULADOR ==\n");
        sb.append("=================\n");

        historial.addLast("Google");
        sb.append("? Visitando: Google\n");
        sb.append("Historial: ").append(historial).append("\n");
        sb.append("Actual: ").append(historial.getLast()).append("\n\n");

        // 2. YouTube
        historial.addLast("YouTube");
        sb.append("? Visitando: YouTube\n");
        sb.append("Historial: ").append(historial).append("\n");
        sb.append("Actual: ").append(historial.getLast()).append("\n\n");

        // 3. Moodle
        historial.addLast("Moodle");
        sb.append("? Visitando: Moodle\n");
        sb.append("Historial: ").append(historial).append("\n");
        sb.append("Actual: ").append(historial.getLast()).append("\n\n");

        // 4. Retroceder
        sb.append("?? Retroceder\n");
        String actual = historial.removeLast();
        historialForward.addFirst(actual);
        sb.append("Historial: ").append(historial).append("\n");
        sb.append("Forward: ").append(historialForward).append("\n");
        sb.append("Actual: ").append(historial.getLast()).append("\n\n");

        // 5. Retroceder otra vez
        sb.append("?? Retroceder\n");
        actual = historial.removeLast();
        historialForward.addFirst(actual);
        sb.append("Historial: ").append(historial).append("\n");
        sb.append("Forward: ").append(historialForward).append("\n");
        sb.append("Actual: ").append(historial.getLast()).append("\n\n");

        // 6. Avanzar
        sb.append("?? Avanzar\n");
        String siguiente = historialForward.removeFirst();
        historial.addLast(siguiente);
        sb.append("Historial: ").append(historial).append("\n");
        sb.append("Forward: ").append(historialForward).append("\n");
        sb.append("Actual: ").append(historial.getLast()).append("\n\n");

        // 7. Nueva página
        sb.append("? Visitar nueva página: GitHub\n");
        historial.addLast("GitHub");
        historialForward.clear();
        sb.append("Historial: ").append(historial).append("\n");
        sb.append("Forward: ").append(historialForward).append("\n");
        sb.append("Actual: ").append(historial.getLast()).append("\n");

        this.resultado = sb.toString();
    }

    private void actualizar() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== HISTORIAL ===\n");
        sb.append("==================\n");

        sb.append("Historial de páginas \n");
        if (historial.isEmpty()) {
            sb.append(" -Vacío-\n");
        } else {
            int pos = 1;
            for (String pagina : historial){
                if (pos == historial.size()){
                    sb.append(pagina).append("(actual)\n");
                } else{
                    sb.append(pagina).append("\n");
                } pos++;
            }
        }

        sb.append("\n Páginas para avanzar: \n");
        if (historialForward.isEmpty()) {
            sb.append("-vacío-\n");
        } else {
            for (String pagina : historialForward){
                sb.append(pagina).append("\n");
            }
        }
        sb.append("\n--- INSTRUCCIONES ---\n");
        sb.append("1. Escribe una página en 'Nueva Página'\n");
        sb.append("2. Haz clic en 'Visitar'\n");
        sb.append("3. Usa 'Retroceder' y 'Avanzar'\n");
        sb.append("4. 'Simulación completa' muestra un ejemplo\n");

        this.resultado = sb.toString();
    }

}
