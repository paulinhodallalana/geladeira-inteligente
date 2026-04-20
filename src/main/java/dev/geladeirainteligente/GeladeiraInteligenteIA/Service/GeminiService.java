package dev.geladeirainteligente.GeladeiraInteligenteIA.Service;

import dev.geladeirainteligente.GeladeiraInteligenteIA.Model.GeladeiraModel;
import dev.geladeirainteligente.GeladeiraInteligenteIA.Repository.GeladeiraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GeminiService {

    private final GeladeiraRepository geladeiraRepository;

    //salvar
    public GeladeiraModel salvarAlimentos(GeladeiraModel geladeiraModel) {
        return geladeiraRepository.save(geladeiraModel);
    }


    //listar

    public List<GeladeiraModel> listarAlimentos() {
        return geladeiraRepository.findAll();

    }

    ;

    //listar por id
    public Optional<GeladeiraModel> listarAlimentosPorId(Long id) {
        return geladeiraRepository.findById(id);
    }

    //criar
    public GeladeiraModel criarAlimentos(GeladeiraModel geladeiraModel) {
        return geladeiraRepository.save(geladeiraModel);
    }

    //deletar
    public void deletarAlimentos(Long id) {
        geladeiraRepository.deleteById(id);
    }

    ;


     public GeladeiraModel atualizar(GeladeiraModel geladeiraModel){
         return geladeiraRepository.save(geladeiraModel);
     }

    }









