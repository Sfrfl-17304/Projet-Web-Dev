package com.academiapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "evaluations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Evaluation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    @ManyToOne(optional = false)
    @JoinColumn(name = "module_id")
    private Module module;

    @Column(name = "note_tp")
    private Double noteTp;

    @Column(name = "note_ds")
    private Double noteDs;

    @Column(name = "note_projet")
    private Double noteProjet;

    @Column(name = "note_participation")
    private Double noteParticipation;

    @Column(name = "note_finale")
    private Double noteFinale;

    @Column(length = 1000)
    private String feedback;

    @Column(name = "date_evaluation")
    private LocalDateTime dateEvaluation;

    @ManyToOne
    @JoinColumn(name = "enseignant_id")
    private Enseignant enseignant;

    @PrePersist
    @PreUpdate
    public void calculerNoteFinale() {
        double total = 0;
        int count = 0;

        if (noteTp != null) {
            total += noteTp * 0.3;
            count++;
        }
        if (noteDs != null) {
            total += noteDs * 0.4;
            count++;
        }
        if (noteProjet != null) {
            total += noteProjet * 0.2;
            count++;
        }
        if (noteParticipation != null) {
            total += noteParticipation * 0.1;
            count++;
        }

        this.noteFinale = count > 0 ? total : null;
    }
}
