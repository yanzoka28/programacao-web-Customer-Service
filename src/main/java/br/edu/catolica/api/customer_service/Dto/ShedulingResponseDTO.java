package br.edu.catolica.api.customer_service.Dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShedulingResponseDTO {

    private Long id;

    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate dateSchedule;

    private List<AvailableResponseDTO> availableResponseDTO;

}

