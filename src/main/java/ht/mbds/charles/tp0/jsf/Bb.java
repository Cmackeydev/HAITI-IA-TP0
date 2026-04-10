package ht.mbds.charles.tp0.jsf;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

@Named
@ViewScoped
public class Bb implements Serializable {

    private String question = "";
    private String reponse = "";
    private String conversation = "";
    private String role = "";
    private boolean premierMessage = true;

    @Inject
    private Modificateur modificateur;

    public List<String> getRoles() {
        return Arrays.asList("Assistant", "Traducteur Anglais-Français", "Guide touristique");
    }

    public String envoyerQuestion() {
        FacesContext ctx = FacesContext.getCurrentInstance();
        boolean erreur = false;

        if (role == null || role.trim().isEmpty()) {
            ctx.addMessage("mainForm:role", new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Veuillez sélectionner un rôle.", null));
            erreur = true;
        }
        if (question == null || question.trim().isEmpty()) {
            ctx.addMessage("mainForm:question", new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Veuillez saisir une question.", null));
            erreur = true;
        }
        if (erreur) {
            return null;
        }

        reponse = modificateur.modifier(question, role, premierMessage);
        premierMessage = false;
        conversation += "* User:\n" + question + "\n* Serveur:\n" + reponse + "\n\n";
        return null;
    }

    public void effacerQuestionReponse() {
        question = "";
        reponse = "";
    }

    public String nouveauChat() {
        return "index.xhtml";
    }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public String getReponse() { return reponse; }
    public void setReponse(String reponse) { this.reponse = reponse; }

    public String getConversation() { return conversation; }
    public void setConversation(String conversation) { this.conversation = conversation; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
