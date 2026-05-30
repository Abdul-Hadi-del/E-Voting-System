package com.evoting.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.evoting.entity.Vote;

public interface VoteRepository extends JpaRepository<Vote, Long> {
}
