package br.com.UWbike.services;

import br.com.UWbike.entity.HistoricoLocMoto;
import br.com.UWbike.repository.HistoricoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HistoricoService {

    @Autowired
    private final HistoricoRepository historicoRepository;

    public HistoricoService(HistoricoRepository historicoRepository) {
        this.historicoRepository = historicoRepository;
    }

    public void salvarHistorico(long idMoto,long idPatio, double x, double y) {
        HistoricoLocMoto hist = new HistoricoLocMoto();
        hist.setIdMoto(idMoto);
        hist.setIdPatio(idPatio);
        hist.setX(x);
        hist.setY(y);
        historicoRepository.save(hist);
    }
}
