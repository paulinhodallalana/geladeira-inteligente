package dev.geladeirainteligente.GeladeiraInteligenteIA.Repository;


import dev.geladeirainteligente.GeladeiraInteligenteIA.Model.GeladeiraModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeladeiraRepository extends JpaRepository<GeladeiraModel, Long> {
}
