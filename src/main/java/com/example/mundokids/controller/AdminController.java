package com.example.mundokids.controller;

import com.example.mundokids.model.Atividade;
import com.example.mundokids.model.Avaliacao;
import com.example.mundokids.repository.AtividadeRepository;
import com.example.mundokids.repository.AvaliacaoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final AtividadeRepository atividadeRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public AdminController(AtividadeRepository atividadeRepository, AvaliacaoRepository avaliacaoRepository) {
        this.atividadeRepository = atividadeRepository;
        this.avaliacaoRepository = avaliacaoRepository;
    }

    @GetMapping({"", "/", "/atividades"})
    public String listarAtividades(Model model) {
        List<Atividade> atividades = atividadeRepository.findAll();
        model.addAttribute("atividades", atividades);
        return "admin/atividades";
    }

    @GetMapping("/atividades/novo")
    public String novaAtividadeForm(Model model) {
        model.addAttribute("atividade", new Atividade());
        model.addAttribute("isEdicao", false);
        return "admin/atividade-form";
    }

    @PostMapping("/atividades")
    public String salvarAtividade(@ModelAttribute Atividade atividade) {
        atividadeRepository.save(atividade);
        return "redirect:/admin/atividades";
    }

    @GetMapping("/atividades/editar/{id}")
    public String editarAtividadeForm(@PathVariable Long id, Model model) {
        Atividade atividade = atividadeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Atividade inválida: " + id));
        model.addAttribute("atividade", atividade);
        model.addAttribute("isEdicao", true);
        return "admin/atividade-form";
    }

    @PostMapping("/atividades/editar/{id}")
    public String atualizarAtividade(@PathVariable Long id, @ModelAttribute Atividade atividadeDetalhes) {
        Atividade atividade = atividadeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Atividade inválida: " + id));

        atividade.setSlug(atividadeDetalhes.getSlug());
        atividade.setTitulo(atividadeDetalhes.getTitulo());
        atividade.setDescricao(atividadeDetalhes.getDescricao());
        atividade.setDisciplina(atividadeDetalhes.getDisciplina());
        atividade.setDisciplinaLabel(atividadeDetalhes.getDisciplinaLabel());
        atividade.setConceito(atividadeDetalhes.getConceito());
        atividade.setTempoMinutos(atividadeDetalhes.getTempoMinutos());
        atividade.setIdade(atividadeDetalhes.getIdade());
        atividade.setEspaco(atividadeDetalhes.getEspaco());
        atividade.setObjetivo(atividadeDetalhes.getObjetivo());
        atividade.setPassosHtml(atividadeDetalhes.getPassosHtml());
        atividade.setDica(atividadeDetalhes.getDica());
        atividade.setMateriaisHtml(atividadeDetalhes.getMateriaisHtml());
        atividade.setConceitoDescricao(atividadeDetalhes.getConceitoDescricao());
        atividade.setImagemUrl(atividadeDetalhes.getImagemUrl());
        atividade.setVideoUrl(atividadeDetalhes.getVideoUrl());

        atividadeRepository.save(atividade);
        return "redirect:/admin/atividades";
    }

    @PostMapping("/atividades/excluir/{id}")
    public String excluirAtividade(@PathVariable Long id) {
        atividadeRepository.deleteById(id);
        return "redirect:/admin/atividades";
    }

    @GetMapping("/avaliacoes")
    public String listarAvaliacoes(Model model) {
        List<Avaliacao> avaliacoes = avaliacaoRepository.findAll();
        model.addAttribute("avaliacoes", avaliacoes);
        return "admin/avaliacoes";
    }
}