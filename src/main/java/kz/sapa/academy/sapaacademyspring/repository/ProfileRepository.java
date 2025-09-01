package kz.sapa.academy.sapaacademyspring.repository;

import kz.sapa.academy.sapaacademyspring.model.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProfileRepository extends JpaRepository<ProfileEntity, Long> {

    @Query(value = "select p.full_name from profiles p where p.bio = ?", nativeQuery = true)
    String findByBio(String bio);
}
