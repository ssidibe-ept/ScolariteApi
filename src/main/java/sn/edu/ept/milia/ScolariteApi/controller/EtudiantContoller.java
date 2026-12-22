package sn.edu.ept.milia.ScolariteApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.ept.milia.ScolariteApi.dto.EtudiantSimple;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;
import sn.edu.ept.milia.ScolariteApi.services.EtudiantService;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/etudiants")
public class EtudiantContoller {

    private final EtudiantService etudiantService;

    @Operation(
            summary = "Liste les étudiants",
            description = "Retourne la liste de tous les etudiants de l'ecole"
    )
    @GetMapping
    public List<EtudiantSimple> getAll(
            @RequestParam(required = false) String search){
        return etudiantService.search(search);
    }

    @GetMapping("/{id}")
    public Etudiant getById(@PathVariable Integer id){
        Optional<Etudiant> res=etudiantService.findById(id);
        if(res.isPresent()){
            Etudiant etudiant=res.get();
            return  etudiant;
        }
        return null;
    }

    @PostMapping
    @Operation(
            summary = "Enregistre un etudiant",
            description = "Permet d'enregistrer un nouvel etudiant, les champs obligatoire sont",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Enregistrement réussi",
                            content = @Content(
                                    examples = {
                                            @ExampleObject("{\n" +
                                                    "  \"id\": 102,\n" +
                                                    "  \"prenom\": \"Abdoulaye\",\n" +
                                                    "  \"nom\": \"Bâ\",\n" +
                                                    "  \"dateNaissance\": \"2026-12-22\",\n" +
                                                    "  \"numCarte\": null\n" +
                                                    "}")
                                    }
                            )
                    ),
                    @ApiResponse(
                            responseCode = "450",
                            description = "Email absent ou vide",
                            content = @Content(
                                    examples = {
                                            @ExampleObject("{\n" +
                                                    "  \"code\": 450,\n" +
                                                    "  \"msg\": \"L'adresse email est obligatoire\"\n" +
                                                    "}")
                                    }
                            )
                    )
            }
    )
    public ResponseEntity<EtudiantSimple> createEtudiant(@RequestBody Etudiant e){
        return etudiantService.create(e);
    }

    @PutMapping
    public void modifEtudiant(@RequestBody Etudiant e){
        etudiantService.update(e);
    }
}
