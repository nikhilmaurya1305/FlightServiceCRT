package org.example.flightservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Data
@Table(name = "flight")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Flight {
    @Id
    private int code;
    private String carrier;
    private String source;
    private String destination;
    private double cost;
}
