package io.github.odevfred.sis_realtime_vote.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.odevfred.sis_realtime_vote.model.Poll;
import io.github.odevfred.sis_realtime_vote.service.PollService;
import lombok.RequiredArgsConstructor;

// Controlador REST responsável pelas operações de enquete e votação.
@RestController
@RequestMapping("/api/polls")
@RequiredArgsConstructor
public class PollController {
    // Serviço com as regras de negócio para enquetes.
    private final PollService pollService;

    // Cria uma nova enquete com opções de voto.
    @PostMapping
    public Poll createPoll(@RequestBody Poll poll) {
        return pollService.createPoll(poll);
    }

    // Lista todas as enquetes cadastradas.
    @GetMapping
    public List<Poll> getAllPolls() {
        return pollService.getAllPolls();
    }
    
    // Registra um voto para a opção informada.
    @PostMapping("/vote/{optionId}")
    public void vote(@PathVariable Long optionId) {
        pollService.vote(optionId);
    }
    
}
