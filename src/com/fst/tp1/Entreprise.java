package com.fst.tp1;

public class Entreprise {
    private Employe[] employeso;
    private int nb;

    public Entreprise() {
        this.employeso = new Employe[4];
        this.nb = 0;
    }

    public void ajouterEmploye(Employe e) {
        if (nb == employeso.length) {
            Employe[] tmp = new Employe[employeso.length * 2];
            System.arraycopy(employeso, 0, tmp, 0, employeso.length);
            employeso = tmp;
        }
        employeso[nb++] = e;
    }

    public void afficherPaie() {
        System.out.println("=== Bulletin de paie ===");
        for (int i = 0; i < nb; i++) {
            System.out.println(employeso[i]);
        }
        System.out.println("Masse salariale totale : "
                + String.format("%.2f", masseSalariale()) + "€");
    }

    public double masseSalariale() {
        double somme = 0;
        for (int i = 0; i < nb; i++) {
            somme += employeso[i].calculerSalaire();
        }
        return somme;
    }
}
