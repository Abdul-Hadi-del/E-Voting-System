package com.evoting.entity;

import jakarta.persistence.*;

@Entity
public class Voter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    @Column(unique = true)
    private String cnic;

    private String password;

    private boolean presVoted = false;
    private boolean natVoted = false;
    private boolean provVoted = false;

    // GETTERS & SETTERS
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getCnic() { return cnic; }
    public void setCnic(String cnic) { this.cnic = cnic; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isPresVoted() { return presVoted; }
    public void setPresVoted(boolean presVoted) { this.presVoted = presVoted; }

    public boolean isNatVoted() { return natVoted; }
    public void setNatVoted(boolean natVoted) { this.natVoted = natVoted; }

    public boolean isProvVoted() { return provVoted; }
    public void setProvVoted(boolean provVoted) { this.provVoted = provVoted; }
}
