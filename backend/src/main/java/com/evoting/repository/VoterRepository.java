package com.evoting.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evoting.entity.Voter;

public interface VoterRepository extends JpaRepository<Voter, Long> {
    Voter findByCnic(String cnic);
}