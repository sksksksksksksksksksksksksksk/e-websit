package com.example.first.database;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Entity
@Data
public class model {
    @Id
    private int id;//must private why beacase the all private mehtide call the getter and setter methode only call now
    private String name;
    private String adress;
    private int mark;



}
