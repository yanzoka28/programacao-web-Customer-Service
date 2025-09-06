package br.edu.catolica.api.customer_service.Service;

import br.edu.catolica.api.customer_service.Dto.AvailableResponseDTO;
import br.edu.catolica.api.customer_service.Dto.AvailableSchedulingRequestDTO;
import br.edu.catolica.api.customer_service.Repository.ISchedulingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static br.edu.catolica.api.customer_service.Constants.ScheduleConstants.SHIFT_LIMIT;

@Service
@RequiredArgsConstructor
public class ScheduleService {
    private final ISchedulingRepository schedulingRepository;

    private AvailableResponseDTO verifyAvailable(AvailableSchedulingRequestDTO requestDTO){
        long total = schedulingRepository.verifyScheduleAvailabel(
                requestDTO.getDateSchedule(),
                requestDTO.getShift(),
                requestDTO.getVetId()
        );
        int availability = Math.max(0, SHIFT_LIMIT - (int)total);
        return new AvailableResponseDTO(requestDTO.getShift(), availability);

    }




}
