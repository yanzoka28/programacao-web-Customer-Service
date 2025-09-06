package br.edu.catolica.api.customer_service.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MedicalCare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime timeCare;

    @OneToOne
    @JoinColumn(name = "schedule_id")
    private Scheduling scheduling;

    @OneToMany(mappedBy = "medicalCare", cascade = CascadeType.ALL)
    private List<ItemProduct> products;

    private BigDecimal total;
    private BigDecimal procederValue;
    private Long petId;
    private Long prodId;




}
