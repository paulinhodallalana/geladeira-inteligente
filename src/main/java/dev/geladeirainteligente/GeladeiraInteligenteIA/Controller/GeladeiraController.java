package dev.geladeirainteligente.GeladeiraInteligenteIA.Controller;


import dev.geladeirainteligente.GeladeiraInteligenteIA.Model.GeladeiraModel;
import dev.geladeirainteligente.GeladeiraInteligenteIA.Service.GeminiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "*")
@RequiredArgsConstructor
@RestController
@RequestMapping("/alimentos")
public class GeladeiraController {

    private final GeminiService geladeiraService;


//criar

    @PostMapping("/criar")
    public ResponseEntity<String> criarAlimentos(@RequestBody GeladeiraModel geladeiraModel) {
        GeladeiraModel alimentosSalvo = geladeiraService.salvarAlimentos(geladeiraModel);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Alimentos criados com sucesso");
    }

    //listar

    @GetMapping("/listar")
    public ResponseEntity<List<GeladeiraModel>> listarAlimentos() {
        List<GeladeiraModel> alimentos = geladeiraService.listarAlimentos();
        return ResponseEntity.ok(alimentos);
    }

    //listar por id


    @GetMapping("/listar/{id}")
    public ResponseEntity<?> listarAlimentosPorId(@PathVariable Long id){

        Optional<GeladeiraModel> alimentos = geladeiraService.listarAlimentosPorId(id);

        if(alimentos.isPresent()){
            return ResponseEntity.ok(alimentos.get());
        } else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Alimento de id: " + id + " não encontrado");
        }
    }


    @DeleteMapping("/deletar/{id}")
    public ResponseEntity<String> deletarPorId(@PathVariable Long id) {

        Optional<GeladeiraModel> alimentos = geladeiraService.listarAlimentosPorId(id);

        if (alimentos.isPresent()) {
            geladeiraService.deletarAlimentos(id);
            return ResponseEntity.ok("Alimento com id: " + id + " deletado.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("ID não encontrado");
        }
    }

      //UPDATE

    @PutMapping("/atualizar/{id}")
    public ResponseEntity<GeladeiraModel> atualizar(@RequestBody GeladeiraModel geladeiraModel,@PathVariable Long id){
        return geladeiraService.listarAlimentosPorId(id)
                .map(itemExistente -> {
                   geladeiraModel.setId(itemExistente.getId());
                   GeladeiraModel atualizado = geladeiraService.atualizar(geladeiraModel);
                   return ResponseEntity.ok(atualizado);

                } )

                .orElse( ResponseEntity.notFound().build());




    }




    }





























