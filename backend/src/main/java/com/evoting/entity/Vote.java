package com.evoting.entity;

import jakarta.persistence.*;

@Entity
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String electionType;
    private String candidate;

    @ManyToOne
    private Voter voter;

    // GETTERS & SETTERS
    public Long getId() { return id; }

    public String getElectionType() { return electionType; }
    public void setElectionType(String electionType) { this.electionType = electionType; }

    public String getCandidate() { return candidate; }
    public void setCandidate(String candidate) { this.candidate = candidate; }

    public Voter getVoter() { return voter; }
    public void setVoter(Voter voter) { this.voter = voter; }
}
