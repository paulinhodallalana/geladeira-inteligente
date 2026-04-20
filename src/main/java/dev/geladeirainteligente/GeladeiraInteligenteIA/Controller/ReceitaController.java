package dev.geladeirainteligente.GeladeiraInteligenteIA.Controller;

import dev.geladeirainteligente.GeladeiraInteligenteIA.Model.GeladeiraModel;
import dev.geladeirainteligente.GeladeiraInteligenteIA.Service.ChatGptService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import dev.geladeirainteligente.GeladeiraInteligenteIA.Repository.GeladeiraRepository;

@RestController
@RequestMapping("/alimentos")
@CrossOrigin(origins = "*")
public class ReceitaController {


    private final ChatGptService chatGptService;
    private final GeladeiraRepository geladeiraRepository;


    public ReceitaController(ChatGptService chatGptService, GeladeiraRepository geladeiraRepository) {
        this.chatGptService = chatGptService;
        this.geladeiraRepository = geladeiraRepository;
    }

    @GetMapping("/receita")
    public Mono<ResponseEntity<String>> gerarReceitaAutomatica() {

        // 1. Busca do banco
        var alimentos = geladeiraRepository.findAll();

        // 2. Se não tiver nada
        if (alimentos.isEmpty()) {
            return Mono.just(ResponseEntity.ok("Geladeira vazia 😢"));
        }

        // 3. Pega só os nomes
        var ingredientes = alimentos.stream()
                .map(GeladeiraModel::getNome)
                .toList();

        // 4. Chama IA
        return chatGptService.gerarReceitaComBaseNoBanco(ingredientes)
                .map(ResponseEntity::ok);
    }



}
