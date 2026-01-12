package com.academiapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "seances")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "module_id")
    private Module module;

    @ManyToOne(optional = false)
    @JoinColumn(name = "enseignant_id")
    private Enseignant enseignant;

    @ManyToOne(optional = false)
    @JoinColumn(name = "salle_id")
    private Salle salle;

    @Column(nullable = false)
    private String groupeTdTp;

    @Column(nullable = false)
    private LocalDateTime dateDebut;

    @Column(nullable = false)
    private LocalDateTime dateFin;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeSeance type;

    private String description;

    public enum TypeSeance {
        COURS,
        TD,
        TP
    }
}
