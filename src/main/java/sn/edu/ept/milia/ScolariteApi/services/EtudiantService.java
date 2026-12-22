package sn.edu.ept.milia.ScolariteApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import sn.edu.ept.milia.ScolariteApi.dto.EtudiantSimple;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.exceptions.ApiException;
import sn.edu.ept.milia.ScolariteApi.repositories.EtudiantRepository;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class EtudiantService {

    private final EtudiantRepository etudiantRepository;

    public List<Etudiant> getAllEtudiants(){
        return etudiantRepository.findAll();
    }

    public List<EtudiantSimple> search(String txt){
        List<Etudiant> etudiants = txt==null || txt.isBlank()
                ? getAllEtudiants(): etudiantRepository.search(txt);

        List<EtudiantSimple> results = etudiants.stream()
                .map(EtudiantSimple::from)
                .toList();
        return results;

    }

    public Optional<Etudiant> findById(Integer id){
        return etudiantRepository.findById(id);
    }


    public ResponseEntity<EtudiantSimple> create(Etudiant e) {
        if (e.getContact()==null
                || e.getContact().getEmail()==null
                || e.getContact().getEmail().isBlank()
        ){
            throw new ApiException(450, "L'adresse email est obligatoire");
        }
        if ( e.getPwd()==null
                || e.getPwd().isBlank()
        ){
            throw new ApiException(451, "Le mot de passse est obligatoire");
        }
        etudiantRepository.save(e);
        EtudiantSimple etudiantSimple=EtudiantSimple.from(e);
        return ResponseEntity.status(201).body(etudiantSimple);
    }

    public void update(Etudiant e) {
        etudiantRepository.save(e);
    }
}
