package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

// Tests unitaires du service Entreprise (Mockito : on simule le repository, pas de base de donnees)
@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    @Test
    void testAddEntreprise() {
        Entreprise e = new Entreprise();
        e.setNom("Esprit");
        e.setAdresse("Tunis");
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise resultat = entrepriseService.addEntreprise(e);

        assertNotNull(resultat);
        assertEquals("Esprit", resultat.getNom());
        verify(entrepriseRepository, times(1)).save(e);
    }

    @Test
    void testUpdateEntreprise() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Esprit");
        e.setAdresse("Ariana");
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise resultat = entrepriseService.updateEntreprise(e);

        assertEquals("Ariana", resultat.getAdresse());
        verify(entrepriseRepository, times(1)).save(e);
    }

    @Test
    void testGetEntrepriseById() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Esprit");
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));

        Entreprise resultat = entrepriseService.getEntrepriseById(1L);

        assertEquals(1L, resultat.getId());
        assertEquals("Esprit", resultat.getNom());
    }

    @Test
    void testGetEntrepriseByIdInexistant() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void testGetAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(new Entreprise(), new Entreprise()));

        assertEquals(2, entrepriseService.getAllEntreprises().size());
    }

    @Test
    void testDeleteEntreprise() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository, times(1)).deleteById(1L);
    }
}
