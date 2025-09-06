package br.edu.catolica.api.customer_service.Dto;

import br.edu.catolica.api.customer_service.Enums.ScheduleShift;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.FutureOrPresent;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AvailableSchedulingRequestDTO {

    private Long vetId;

    @JsonFormat(pattern = "dd-MM-yyyy")
    @FutureOrPresent(message = "Data inválida")
    private LocalDate dateSchedule;
    private ScheduleShift shift;



}
