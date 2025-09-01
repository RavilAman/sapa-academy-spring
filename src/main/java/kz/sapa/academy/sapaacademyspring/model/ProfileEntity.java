package kz.sapa.academy.sapaacademyspring.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "profiles")
public class ProfileEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String fullName;

    private String bio;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true) // owning side, has FK column
    @JsonBackReference
    private UserEntity userEntity;

    @Override
    public String toString() {
        return "ProfileEntity{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", bio='" + bio + '\'' +
                '}';
    }
}
