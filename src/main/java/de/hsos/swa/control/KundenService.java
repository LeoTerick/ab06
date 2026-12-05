package de.hsos.swa.control;

import java.util.Collection;

import de.hsos.swa.entity.Adresse;
import de.hsos.swa.entity.Kunde;

public interface KundenService {
    void kundeAnlegen(String name);
    Collection<Kunde> kundenAbfragen();
    Kunde kundeAbfragen(Long kundennr);
    boolean kundeLoeschen(Long kundennr);
    void adresseAnlegen(Long kundennr, Adresse adr);
    void adresseAendern(Long kundennr, Adresse neueAdr);
    Adresse adresseAbfragen(Long kundennr);
    boolean adresseLoeschen(Long kundennr);
}
