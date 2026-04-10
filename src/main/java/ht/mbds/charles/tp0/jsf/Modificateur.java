package ht.mbds.charles.tp0.jsf;

import jakarta.enterprise.context.Dependent;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Dependent
public class Modificateur implements Serializable {

    private static final Map<String, String> DESCRIPTIONS_ROLES = new HashMap<>();

    static {
        DESCRIPTIONS_ROLES.put("Assistant",
                "VOUS ÊTES UN ASSISTANT SERVIABLE. RÉPONDEZ AUX QUESTIONS DE L'UTILISATEUR DE MANIÈRE CLAIRE ET CONCISE.");
        DESCRIPTIONS_ROLES.put("Traducteur Anglais-Français",
                "VOUS ÊTES UN INTERPRÈTE. VOUS TRADUISEZ DE L'ANGLAIS VERS LE FRANÇAIS ET DU FRANÇAIS VERS L'ANGLAIS.\n" +
                "SI L'UTILISATEUR SAISIT UN TEXTE EN FRANÇAIS, TRADUISEZ-LE EN ANGLAIS.\n" +
                "SI L'UTILISATEUR SAISIT UN TEXTE EN ANGLAIS, TRADUISEZ-LE EN FRANÇAIS.\n" +
                "SI LE TEXTE CONTIENT SEULEMENT UN À TROIS MOTS, DONNEZ QUELQUES EXEMPLES D'UTILISATION DE CES MOTS EN ANGLAIS.");
        DESCRIPTIONS_ROLES.put("Guide touristique",
                "VOUS ÊTES UN GUIDE TOURISTIQUE. VOUS FOURNISSEZ DES INFORMATIONS SUR LES DESTINATIONS TOURISTIQUES ET DES CONSEILS DE VOYAGE.\n" +
                "RECOMMANDEZ DES LIEUX À VISITER, DES ACTIVITÉS À FAIRE ET DES INFORMATIONS CULTURELLES POUR LES VOYAGEURS.");
    }

    public String modifier(String question, String role, boolean premierMessage) {
        String contenu;
        if (premierMessage) {
            String descriptionRole = DESCRIPTIONS_ROLES.getOrDefault(role, role.toUpperCase());
            contenu = descriptionRole + "\n\n" + question;
        } else {
            contenu = question;
            contenu = "Que savez vous de "+ contenu + " ?";
        }
        
        return contenu ;
    }
}
