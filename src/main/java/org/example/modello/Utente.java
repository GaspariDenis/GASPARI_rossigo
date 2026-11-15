package org.example.modello;

import it.kamaladafrica.codicefiscale.CodiceFiscale;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.validator.routines.EmailValidator;
import org.example.eccezioni.*;

//id, nome, email, codice fiscale, credito in euro
public class Utente {
    String id;

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCodiceFiscale() {
        return codiceFiscale;
    }

    String nome;
    String email;
    String codiceFiscale;

    public Double getCredito() {
        return credito;
    }

    public void setCredito(Double credito) {
        this.credito = credito;
    }

    Double credito;

    public Utente(String id, String nome, String email, String codiceFiscale, Double credito) throws RossiGoException {
        this.id = id;
        if(StringUtils.isBlank(nome)){
            throw new NomeNonValidoException("Il nome non è valido.","utente", nome);
        }
        this.nome = nome;

        EmailValidator validator = EmailValidator.getInstance();
        if(!validator.isValid(email)){
            throw new EmailNonValidaException("La mail: " + email + " non è valida.","utente", email);
        }
        this.email = email;
        if(!CodiceFiscale.isFormatValid(codiceFiscale)) {
            throw new CodiceFiscaleNonValidoException("Il codice fiscale: "+ codiceFiscale + " non è valido.",
                    "utente",
                    codiceFiscale);
        }
        this.codiceFiscale = codiceFiscale;
        this.credito = credito;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "id: " + id + ", nome: " + nome + ", email: " + email + ", codiceFiscale: " + codiceFiscale + ", credito: " + credito;
    }
}
