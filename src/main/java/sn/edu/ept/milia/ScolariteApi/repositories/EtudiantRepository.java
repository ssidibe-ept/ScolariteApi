package sn.edu.ept.milia.ScolariteApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.edu.ept.milia.ScolariteApi.entities.Etudiant;

import java.util.List;
import java.util.Optional;

public interface EtudiantRepository extends JpaRepository<Etudiant,Integer> {

    @Query("select e from Etudiant e " +
            "where e.contact.email = :username or e.contact.telephone1=:username")
    Optional<Etudiant> login(@Param("username") String username);

    @Query("select e from Etudiant e" +
            " where e.prenom like %:txt%" +
            " or e.nom like %:txt%" +
            " or e.contact.telephone1 like %:txt%" +
            " or cast(e.genre as string) = :txt")
    List<Etudiant> search(@Param("txt")String txt);
}
