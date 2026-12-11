// Ultimate Tris — Programmazione Orientata agli Oggetti e Laboratori, Udine, a.a. 2026-27
package tris;

import griglia.Griglia;

/**
 * Il computer che vince se può, altrimenti blocca. Fra le mosse valide sceglie, in quest'ordine:
 * 1. una mossa che vince la partita;
 * 2. se non c'è, una mossa che vince un tris piccolo;
 * 3. se non c'è, una mossa che blocca: una casella dove l'avversario, se ci giocasse lui,
 *    vincerebbe quel tris piccolo;
 * 4. se non c'è, una mossa valida qualunque.
 * Se a un passo le mosse buone sono più di una, ne sceglie una qualunque.
 */
public class VinceOBlocca implements Giocatore {

    @Override
    public Mossa scegli(UltimateTris partita) {
        Mossa vincePiccolo = null;
        Mossa blocca = null;
        Mossa valida = null;
        
        // controllo ogni griglia
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                Griglia<Segno> copiaPiccola = copiaTrisPiccolo(partita, rg, cg);
                // controllo se ci sono tris nella griglia piccola
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        // controllo i tris che posso fare
                        if (!partita.isValida(rg, cg, r, c)) continue;
                        valida = new Mossa(rg, cg, r, c);
                        if (faTris(copiaPiccola, r, c, partita.getTurno())) {
                            vincePiccolo = new Mossa(rg, cg, r, c);
                            if (vincePartita(partita, rg, cg)) {
                                return vincePiccolo;
                            }
                        }
                        // controllo i tris dell'avversario
                        if (faTris(copiaPiccola, r, c, partita.getTurno().altro())) {
                            blocca = new Mossa(rg, cg, r, c);
                        }
                    }
                }
            }
        }

        if (vincePiccolo != null) return vincePiccolo;
        if (blocca != null) return blocca;
        return valida;
    }

    // crea la copia della griglia
    private Griglia<Segno> copiaTrisPiccolo(UltimateTris partita, int rg, int cg) {
        Griglia<Segno> copia = new Griglia<>(3, 3);
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                Segno s = partita.get(rg, cg, r, c);
                if (s != null) {
                    copia.metti(r, c, s);
                }
            }
        }
        return copia;
    }
    
    // se il segno inserito farebbe tris, non modifica la griglia
    private boolean faTris(Griglia<Segno> griglia, int r, int c, Segno segno) {
        if (!griglia.isVuota(r, c)) return false;
        griglia.metti(r, c, segno);
        if (griglia.tris() == segno) {
            griglia.svuota(r, c);
            return true;
        }
        else {
            griglia.svuota(r, c);
            return false;
        }
    }
    
    // Controlla se la griglia piccola in rg cg vincente fa un tris nella griglia grande
    private boolean vincePartita(UltimateTris partita, int rg, int cg) {
        Griglia<Segno> copiaGrande = new Griglia<>(3, 3);
        // copia del tris grande originale
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (partita.getVincitore(i, j) == null) continue;
                if (partita.getVincitore(i, j) == partita.getTurno()) {
                    copiaGrande.metti(i, j, partita.getTurno());
                }
                else {
                    copiaGrande.metti(i, j, partita.getTurno().altro());
                }
            }
        }
        // metto la vittoria nuova
        copiaGrande.metti(rg, cg, partita.getTurno());

        if (copiaGrande.tris() == partita.getTurno()) return true;
        return false;
    }
}
