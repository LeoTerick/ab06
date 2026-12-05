package de.hsos.swa.control;

import java.util.Collection;

import de.hsos.swa.entity.Adresse;
import de.hsos.swa.entity.Kunde;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class KundenRepoInControl implements KundenService{

    

    @Override
    public void kundeAnlegen(String name) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'kundeAnlegen'");
    }

    @Override
    public Collection<Kunde> kundenAbfragen() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'kundenAbfragen'");
    }

    @Override
    public Kunde kundeAbfragen(Long kundennr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'kundeAbfragen'");
    }

    @Override
    public boolean kundeLoeschen(Long kundennr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'kundeLoeschen'");
    }

    @Override
    public void adresseAnlegen(Long kundennr, Adresse adr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'adresseAnlegen'");
    }

    @Override
    public void adresseAendern(Long kundennr, Adresse neueAdr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'adresseAendern'");
    }

    @Override
    public Adresse adresseAbfragen(Long kundennr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'adresseAbfragen'");
    }

    @Override
    public boolean adresseLoeschen(Long kundennr) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'adresseLoeschen'");
    }

}
