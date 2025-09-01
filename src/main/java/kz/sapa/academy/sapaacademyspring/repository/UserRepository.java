package kz.sapa.academy.sapaacademyspring.repository;

import kz.sapa.academy.sapaacademyspring.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {

    UserEntity findByUsername(String username);
}
