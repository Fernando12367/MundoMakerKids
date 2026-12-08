package com.example.mundokids.model;

import jakarta.persistence.*;

@Entity
@Table(name = "atividades")
public class Atividade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String slug;

    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descricao;

    private String disciplina; // "p" = Português, "m" = Matemática, "f" = Folclore
    private String disciplinaLabel;
    private String conceito;
    private int tempoMinutos;

    private String idade;
    private String espaco;

    @Column(columnDefinition = "TEXT")
    private String objetivo;

    @Column(columnDefinition = "TEXT")
    private String passosHtml;

    @Column(columnDefinition = "TEXT")
    private String dica;

    @Column(columnDefinition = "TEXT")
    private String materiaisHtml;

    @Column(columnDefinition = "TEXT")
    private String conceitoDescricao;

    @Column(columnDefinition = "TEXT")
    private String imagemUrl;

    @Column(columnDefinition = "TEXT")
    private String videoUrl;

    public Atividade() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSlug() { return slug; }
    public void setSlug(String slug) { this.slug = slug; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getDisciplina() { return disciplina; }
    public void setDisciplina(String disciplina) { this.disciplina = disciplina; }

    public String getDisciplinaLabel() { return disciplinaLabel; }
    public void setDisciplinaLabel(String disciplinaLabel) { this.disciplinaLabel = disciplinaLabel; }

    public String getConceito() { return conceito; }
    public void setConceito(String conceito) { this.conceito = conceito; }

    public int getTempoMinutos() { return tempoMinutos; }
    public void setTempoMinutos(int tempoMinutos) { this.tempoMinutos = tempoMinutos; }

    public String getTempoLabel() { return tempoMinutos + " min"; }

    public String getIdade() { return idade; }
    public void setIdade(String idade) { this.idade = idade; }

    public String getEspaco() { return espaco; }
    public void setEspaco(String espaco) { this.espaco = espaco; }

    public String getObjetivo() { return objetivo; }
    public void setObjetivo(String objetivo) { this.objetivo = objetivo; }

    public String getPassosHtml() { return passosHtml; }
    public void setPassosHtml(String passosHtml) { this.passosHtml = passosHtml; }

    public String getDica() { return dica; }
    public void setDica(String dica) { this.dica = dica; }

    public String getMateriaisHtml() { return materiaisHtml; }
    public void setMateriaisHtml(String materiaisHtml) { this.materiaisHtml = materiaisHtml; }

    public String getConceitoDescricao() { return conceitoDescricao; }
    public void setConceitoDescricao(String conceitoDescricao) { this.conceitoDescricao = conceitoDescricao; }

    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }

    public String getVideoUrl() { return videoUrl; }
    public void setVideoUrl(String videoUrl) { this.videoUrl = videoUrl; }

    public String getVideoEmbedUrl() {
        if (videoUrl == null || videoUrl.isBlank()) {
            return null;
        }
        String url = videoUrl.trim();
        if (url.contains("youtube.com/watch?v=")) {
            String id = url.substring(url.indexOf("v=") + 2);
            int amp = id.indexOf('&');
            if (amp != -1) id = id.substring(0, amp);
            return "https://www.youtube.com/embed/" + id;
        }
        if (url.contains("youtu.be/")) {
            String id = url.substring(url.indexOf("youtu.be/") + 9);
            int q = id.indexOf('?');
            if (q != -1) id = id.substring(0, q);
            return "https://www.youtube.com/embed/" + id;
        }
        if (url.contains("youtube.com/shorts/")) {
            String id = url.substring(url.indexOf("shorts/") + 7);
            int q = id.indexOf('?');
            if (q != -1) id = id.substring(0, q);
            return "https://www.youtube.com/embed/" + id;
        }
        return url;
    }
}