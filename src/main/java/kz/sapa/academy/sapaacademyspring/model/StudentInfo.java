package kz.sapa.academy.sapaacademyspring.model;

import lombok.Data;

import java.io.Serializable;

@Data
public class StudentInfo implements Serializable {

    private String firstName;
    private String lastName;
    private int age;
}
