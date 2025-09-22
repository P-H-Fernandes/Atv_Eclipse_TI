package Exemplo.Model;

import java.time.LocalDateTime;

public class X {
    private Integer id;
    private String nome;
    private String descricao;
    private LocalDateTime criadoEm;

    public X() {}

    public X(Integer id, String nome, String descricao, LocalDateTime criadoEm) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.criadoEm = criadoEm;
    }

    // getters e setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDateTime getCriadoEm() { return criadoEm; }
    public void setCriadoEm(LocalDateTime criadoEm) { this.criadoEm = criadoEm; }

    @Override
    public String toString() {
        return "X{id=" + id + ", nome='" + nome + '\'' + ", descricao='" + descricao + '\'' + ", criadoEm=" + criadoEm + '}';
    }
}
