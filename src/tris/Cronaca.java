// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import java.util.ArrayList;
import java.util.List;

/**
 * Lo spettatore che scrive la cronaca di una partita: una riga per ogni mossa, e una riga in più
 * quando la mossa vince un tris piccolo o fa finire la partita. Le righe, nell'ordine:
 *   «X 1 1 0 2»                    la mossa: il segno, poi rigaGrande, colonnaGrande, riga, colonna;
 *   «X vince il tris piccolo 1 1»  se con quella mossa X ha vinto il tris piccolo (1, 1);
 *   «X vince la partita»           se con quella mossa X ha vinto la partita;
 *   «Pari»                         se con quella mossa la partita è finita e nessuno l'ha vinta.
 * Gli spazi sono uno solo, nessuno spazio in fondo.
 */
public class Cronaca implements Spettatore {
    // scrivete qui i campi che vi servono
    private final UltimateTris partita;
    private final List<String> righe;

    /** Una cronaca ancora vuota della partita. Per scriverla va aggiunta come spettatore della stessa partita. */
    public Cronaca(UltimateTris partita) {
        this.partita = partita;
        this.righe = new ArrayList<>();
    }

    @Override
    public void mossaFatta(Mossa mossa, Segno segno) {
        String mossaStringa = segno.toString() + " " + mossa.rigaGrande() + " " + mossa.colonnaGrande() + " " + mossa.riga() + " " + mossa.colonna();
        righe.add(mossaStringa);
        // X ha vinto il tris piccolo
        if (partita.getVincitore(mossa.rigaGrande(), mossa.colonnaGrande()) == segno) {
            String vincitorePiccolo = segno.toString() + " vince il tris piccolo " + mossa.rigaGrande() + " " + mossa.colonnaGrande();
            righe.add(vincitorePiccolo);
        }
        // X ha vinto la partita
        if (partita.getVincitore() == segno) {
            String vincitoreGrande = segno.toString() + " vince la partita";
            righe.add(vincitoreGrande);
        }
        // partita pari
        else if (partita.isFinita()) {
            righe.add("Pari");
        }
    }

    /** Le righe scritte fin qui, in una lista nuova: cambiarla non cambia la cronaca. */
    public List<String> getRighe() {
        return new ArrayList<>(righe); // scrivete qui
    }
}
