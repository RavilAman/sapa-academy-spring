package kz.sapa.academy.sapaacademyspring.controller;

import jakarta.transaction.Transactional;
import kz.sapa.academy.sapaacademyspring.dto.ProfileDto;
import kz.sapa.academy.sapaacademyspring.model.ProfileEntity;
import kz.sapa.academy.sapaacademyspring.model.UserEntity;
import kz.sapa.academy.sapaacademyspring.repository.ProfileRepository;
import kz.sapa.academy.sapaacademyspring.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Log4j2
@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {

    private UserRepository userRepository;
    private ProfileRepository profileRepository;

    @GetMapping
    public List<UserEntity> printAll() {
        List<UserEntity> allUserEntities = userRepository.findAll();
        log.info("Found users: {}", allUserEntities);

        return allUserEntities;
    }

    @GetMapping("/by-username/{username}")
    public UserEntity findByUserName(@PathVariable("username") String username) {
        return userRepository.findByUsername(username);
    }

    @PostMapping("/profile/update")
    @Transactional
    public void printProfiles(@RequestBody ProfileDto dto) {
        String fullName = profileRepository.findByBio(dto.getBio());
        log.info("fullName: {}", fullName);
//        Optional<ProfileEntity> updatedEntity = profileRepository.findById(dto.getId());
//        log.info("Updated entity: {}", updatedEntity.get());
    }
}
