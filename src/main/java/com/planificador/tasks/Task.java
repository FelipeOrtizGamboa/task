package com.planificador.tasks;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;

// Entidad: cada objeto Task es una fila de la tabla "tasks" en PostgreSQL
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @Column(length = 1000)
    private String description; // opcional

    @NotNull(message = "La fecha de entrega es requerida")
    private LocalDate dueDate;  // en la BD se guarda como due_date

    @NotBlank(message = "El estado no puede estar vacío")
    @Pattern(regexp = "PENDING|IN_PROGRESS|DONE",
             message = "El estado debe ser PENDING, IN_PROGRESS o DONE")
    private String status;

    // JPA necesita un constructor vacío
    public Task() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
