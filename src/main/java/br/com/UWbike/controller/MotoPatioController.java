package br.com.UWbike.controller;

import br.com.UWbike.dto.*;
import br.com.UWbike.entity.Moto;
import br.com.UWbike.entity.MotoPatio;
import br.com.UWbike.entity.Patio;
import br.com.UWbike.exceptions.IdNaoEncontradoException;
import br.com.UWbike.services.HistoricoService;
import br.com.UWbike.services.MotoPatioService;
import br.com.UWbike.services.MotoService;
import br.com.UWbike.services.PatioService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/moto-patio")
@CrossOrigin(origins = "*")
public class MotoPatioController {

    @Autowired
    private MotoPatioService motoPatioService;

    @Autowired
    private MotoService motoService;

    @Autowired
    private PatioService patioService;

    @Autowired
    private HistoricoService historicoService;

    @PostMapping
    public ResponseEntity<MotoPatioResponseDto> adicionarMotoAoPatio(@RequestBody @Valid MotoPatioRequestDto dto) {
        try {
            MotoPatio motoPatio = motoPatioService.adicionarMotoAoPatio(dto.getIdMoto(),dto.getIdPatio());

            return ResponseEntity.ok(new MotoPatioResponseDto(motoPatio.getId(),motoPatio.getMoto(),motoPatio.getPatio(),
                    motoPatio.getDataHoraEntrada(),motoPatio.getDataHoraSaida()));

        } catch (IdNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MotoPatioResponseDto> adicionarSaidaDeMoto(@PathVariable Long id){
        try {
            MotoPatio motoPatio = motoPatioService.adicionarSaidaMoto(id);

            return ResponseEntity.ok(new MotoPatioResponseDto(motoPatio.getId(),motoPatio.getMoto(),motoPatio.getPatio(),
                    motoPatio.getDataHoraEntrada(),motoPatio.getDataHoraSaida()));

        } catch (IdNaoEncontradoException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/salvarHistorico")
    public ResponseEntity<Void> salvarHistorico(@RequestBody HistoricoRequestDto request) {
        try {
            historicoService.salvarHistorico(request.getIdMoto(), request.getIdPatio(), request.getPosicaoX(), request.getPosicaoY());
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("/posicao")

    public ResponseEntity<Moto> calcularPosicaoMoto(@Valid @RequestBody PosicaoRequestDto posicaoRequestDto) {

        try {
            Moto motoSimulada = motoPatioService.calcularPosicaoMoto(posicaoRequestDto.getIdMoto(), posicaoRequestDto.getIdPatio(),
                    posicaoRequestDto.getD1(), posicaoRequestDto.getD2(),
                    posicaoRequestDto.getD3());
            return ResponseEntity.ok(motoSimulada);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

}


