package br.edu.catolica.api.customer_service.Dto;

import br.edu.catolica.api.customer_service.Enums.ScheduleShift;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

public record AvailableResponseDTO(ScheduleShift shift, int availableNumber) {
}
