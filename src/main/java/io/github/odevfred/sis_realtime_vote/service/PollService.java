package io.github.odevfred.sis_realtime_vote.service;

import java.util.List;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import io.github.odevfred.sis_realtime_vote.model.Poll;
import io.github.odevfred.sis_realtime_vote.model.VoteOption;
import io.github.odevfred.sis_realtime_vote.repository.PollRepository;
import io.github.odevfred.sis_realtime_vote.repository.VoteOptionRepository;
import lombok.RequiredArgsConstructor;

// Serviço com regras de negócio para criação de enquetes e contabilização de votos.
@Service
@RequiredArgsConstructor
public class PollService {
    // Repositório de enquetes.
    private final PollRepository pollRepository;

    // Repositório de opções de voto.
    private final VoteOptionRepository voteOptionRepository;

    // Template de mensageria para notificar clientes conectados via WebSocket.
    private final SimpMessagingTemplate messagingTemplate;

    // Cria uma enquete e prepara as opções com relacionamento e contador inicial.
    public Poll createPoll(Poll poll) {
        if (poll.getOptions() != null) {
            poll.getOptions().forEach(option -> {
                // Garante o vínculo bidirecional para persistência em cascata.
                option.setPoll(poll);

                // Inicializa o contador de votos ao criar a opção.
                option.setVoteCount(0L);
            });
        }
        Poll savedPoll = pollRepository.save(poll);
        
        // Publica a lista atualizada para todos os assinantes no front-end.
        messagingTemplate.convertAndSend("/topic/polls", pollRepository.findAll());
        
        return savedPoll;
    }

    // Registra um voto em uma opção e notifica os clientes com o estado atualizado.
    public void vote(Long optionId) {
        VoteOption option = voteOptionRepository.findById(optionId)
                        .orElseThrow(() -> new RuntimeException("Opção de voto não encontrada com o ID: " + optionId));
        
        // Incrementa o total de votos da opção escolhida.
        option.setVoteCount(option.getVoteCount() + 1);

        voteOptionRepository.save(option);

        // Reenvia a lista de enquetes para atualização em tempo real da interface.
        messagingTemplate.convertAndSend("/topic/polls", pollRepository.findAll());
    }

    // Retorna todas as enquetes persistidas.
    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

}
