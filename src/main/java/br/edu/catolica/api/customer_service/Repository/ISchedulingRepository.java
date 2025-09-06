package br.edu.catolica.api.customer_service.Repository;

import br.edu.catolica.api.customer_service.Entity.Scheduling;
import br.edu.catolica.api.customer_service.Enums.ScheduleShift;
import lombok.extern.java.Log;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;

public interface ISchedulingRepository extends JpaRepository<Scheduling, Long> {

    @Query("SELECT count(s) FROM Scheduling s WHERE " +
            "s.dateSchedule = :dateSchedule " +
            "and s.shift in :shift " +
            "and s.vetId = :vetId")
    Long verifyScheduleAvailabel(LocalDate dateSchedule, ScheduleShift shift, Long vetId);


}
