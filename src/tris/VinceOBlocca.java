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
        Mossa ultimaValida = null;
        Mossa ultimaVincentePiccolo = null;
        
        for (int rg = 0; rg < 3; rg++) {
            for (int cg = 0; cg < 3; cg++) {
                if (partita.getVincitore(rg, cg) != null) continue;
                Griglia<Segno> copiaPiccola = new Griglia<>(3, 3);
                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (partita.get(rg, cg, r, c) != null) {
                            copiaPiccola.metti(r, c, partita.get(rg, cg, r, c));
                        }
                    }
                }

                for (int r = 0; r < 3; r++) {
                    for (int c = 0; c < 3; c++) {
                        if (!partita.isValida(rg, cg, r, c)) continue;
                        ultimaValida = new Mossa(rg, cg, r, c);
                        copiaPiccola.metti(r, c, partita.getTurno());
                        if (copiaPiccola.tris() == partita.getTurno()) {
                            ultimaVincentePiccolo = new Mossa(rg, cg, r, c);
                            if (vittoriaGrande(rg, cg, partita)) return ultimaVincentePiccolo;
                        }
                        copiaPiccola.svuota(r, c);
                    }
                }
            }
        }

        if (ultimaVincentePiccolo != null) return ultimaVincentePiccolo;
        
    }

    // Controlla se la griglia piccola in rg cg vincente fa un tris nella griglia grande
    private boolean vittoriaGrande(int rg, int cg, UltimateTris partita) {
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
