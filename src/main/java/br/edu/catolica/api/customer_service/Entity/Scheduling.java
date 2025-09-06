package br.edu.catolica.api.customer_service.Entity;

import br.edu.catolica.api.customer_service.Enums.ScheduleShift;
import br.edu.catolica.api.customer_service.Enums.ScheduleStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Scheduling {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vetId;
    private Long petId;

    @OneToOne(mappedBy = "scheduling")
    private MedicalCare medicalCare;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate dateSchedule;

    @Enumerated(EnumType.STRING)
    private ScheduleShift shift;

    @Enumerated(EnumType.STRING)
    private ScheduleStatus status;



}
