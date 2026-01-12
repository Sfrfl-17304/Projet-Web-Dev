package com.academiapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "enseignants")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Enseignant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @Column(nullable = false)
    private String grade;

    @Column(nullable = false)
    private String specialite;

    @Column(name = "charge_horaire")
    private Integer chargeHoraire = 0;

    @ElementCollection
    @CollectionTable(name = "enseignant_competences", joinColumns = @JoinColumn(name = "enseignant_id"))
    @Column(name = "competence")
    private Set<String> competences = new HashSet<>();

    @OneToMany(mappedBy = "enseignantResponsable")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Module> modulesResponsable = new HashSet<>();

    @ManyToMany(mappedBy = "enseignants")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Module> modulesAssocies = new HashSet<>();
}
