package br.com.UWbike.repository;

import br.com.UWbike.entity.HistoricoLocMoto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HistoricoRepository extends JpaRepository<HistoricoLocMoto,Long> {
}
