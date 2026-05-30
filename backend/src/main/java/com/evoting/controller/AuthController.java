package com.evoting.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.evoting.entity.Voter;
import com.evoting.repository.VoterRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private VoterRepository voterRepo;

    @PostMapping("/login")
    public String login(@RequestBody Voter input) {

        Voter voter = voterRepo.findByCnic(input.getCnic());

        if (voter != null && voter.getPassword().equals(input.getPassword())) {
            return "LOGIN_SUCCESS:" + voter.getId();
        }
        return "LOGIN_FAILED";
    }
}
