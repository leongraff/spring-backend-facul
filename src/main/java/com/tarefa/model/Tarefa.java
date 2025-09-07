package com.tarefa.model;
import org.hibernate.annotations.DynamicUpdate;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;

@Entity
@DynamicUpdate  
@Table(name = "TAREFA")
public class Tarefa {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nome", nullable = false, length = 60)
    private String nome;
    
    @Column(nullable = false, name = "data_entrega", columnDefinition = "DATE")
    @DateTimeFormat(pattern = "dd/MM/yyyy")  // ← FORMATO BRASILEIRO
    private LocalDate dataEntrega;
    
    @Column(name = "responsavel", nullable = false, length = 60)
    private String responsavel;
    
    public Tarefa() {}
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    
    public LocalDate getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(LocalDate dataEntrega) { this.dataEntrega = dataEntrega; }
    
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
    
    @Override
    public String toString() {
        return "Tarefa{id=" + id + ", nome=='" + nome + "', dataEntrega=" + dataEntrega + ", responsavell='" + responsavel + "'}";
    }
}