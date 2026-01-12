package com.academiapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "modules")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Module {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String filiere;

    @Column(nullable = false)
    private Integer semestre;

    @Column(name = "volume_horaire", nullable = false)
    private Integer volumeHoraire;

    @ElementCollection
    @CollectionTable(name = "module_competences_requises", joinColumns = @JoinColumn(name = "module_id"))
    @Column(name = "competence")
    private Set<String> competencesRequises = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "enseignant_responsable_id")
    private Enseignant enseignantResponsable;

    @ManyToMany
    @JoinTable(
        name = "module_enseignants",
        joinColumns = @JoinColumn(name = "module_id"),
        inverseJoinColumns = @JoinColumn(name = "enseignant_id")
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Enseignant> enseignants = new HashSet<>();

    @ManyToMany
    @JoinTable(
        name = "module_etudiants",
        joinColumns = @JoinColumn(name = "module_id"),
        inverseJoinColumns = @JoinColumn(name = "etudiant_id")
    )
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Etudiant> etudiants = new HashSet<>();

    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Evaluation> evaluations = new HashSet<>();
}
