package tn.esprit.backend;

public class BugDemo {

    // Bug 1 : NullPointerException si existe = false
    public int longueurNom(boolean existe) {
        String nom = null;
        if (existe) {
            nom = "DevOps";
        }
        return nom.length();
    }

    // Bug 2 : comparaison de deux String avec == au lieu de equals()
    public boolean memeNom(String nom1, String nom2) {
        return nom1 == nom2;
    }
}
