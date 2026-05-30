package com.evoting.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.evoting.entity.Vote;
import com.evoting.entity.Voter;
import com.evoting.repository.VoteRepository;
import com.evoting.repository.VoterRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/vote")
public class VoteController {

    @Autowired
    private VoterRepository voterRepo;

    @Autowired
    private VoteRepository voteRepo;

    @PostMapping("/{type}")
    public String vote(
            @PathVariable String type,
            @RequestParam Long voterId,
            @RequestParam String candidate) {

        Voter voter = voterRepo.findById(voterId).orElse(null);
        if (voter == null) return "ERROR";

        if (type.equals("presidential") && voter.isPresVoted()) return "ALREADY_VOTED";
        if (type.equals("national") && voter.isNatVoted()) return "ALREADY_VOTED";
        if (type.equals("provincial") && voter.isProvVoted()) return "ALREADY_VOTED";

        Vote vote = new Vote();
        vote.setElectionType(type);
        vote.setCandidate(candidate);
        vote.setVoter(voter);
        voteRepo.save(vote);

        if (type.equals("presidential")) voter.setPresVoted(true);
        if (type.equals("national")) voter.setNatVoted(true);
        if (type.equals("provincial")) voter.setProvVoted(true);

        voterRepo.save(voter);
        return "VOTE_SUCCESS";
    }
}
