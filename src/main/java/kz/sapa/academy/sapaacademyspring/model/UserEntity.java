package kz.sapa.academy.sapaacademyspring.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    // 1-to-1 with Profile
    @OneToOne(mappedBy = "userEntity", cascade = CascadeType.ALL, orphanRemoval = true) // inverse side
    @JsonManagedReference
    private ProfileEntity profileEntity;

    // 1-to-many with Orders
    @OneToMany(mappedBy = "userEntity", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("user-orders")
    private List<OrderEntity> orderEntities;

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", profileId=" + profileEntity.getId() +
                '}';
    }
}
