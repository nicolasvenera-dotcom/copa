package com.example.copa.service;

import com.example.copa.model.Partida;
import com.example.copa.model.Selecao;
import com.example.copa.Repository.PartidaRepository;
import com.example.copa.Repository.SelecaoRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PartidaService {

    private final PartidaRepository partidaRepository;
    private final SelecaoRepository selecaoRepository;

    @Transactional
    public Partida registrar(Partida partida) {
        Selecao selecao = selecaoRepository.findById(partida.getSelecao().getId())
                .orElseThrow(() -> new RuntimeException("Seleção não encontrada"));

        // Validação de estoque de jogadores disponíveis
        if (selecao.getJogadoresDisponiveis() < partida.getQuantidade()) {
            throw new RuntimeException("Quantidade indisponível de jogadores");
        }

        selecao.setJogadoresDisponiveis(selecao.getJogadoresDisponiveis() - partida.getQuantidade());
        selecaoRepository.save(selecao);

        partida.setSelecao(selecao);
        return partidaRepository.save(partida);
    }
}