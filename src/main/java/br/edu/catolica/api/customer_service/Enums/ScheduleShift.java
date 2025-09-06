package br.edu.catolica.api.customer_service.Enums;

import com.fasterxml.jackson.annotation.JsonValue;

public enum ScheduleShift {

    MORNING("manha"),
    AFTERNOON("tarde");

    private final String value;

    ScheduleShift(String value){
        this.value = value;
    }

    @JsonValue
    public String getValue(){
        return value;
    }

    public static ScheduleShift fromJson(String value){
        for(ScheduleShift scheduleShift : ScheduleShift.values()){
            if (scheduleShift.value.equalsIgnoreCase(value)){
                return scheduleShift;
            }
        }
        throw new IllegalArgumentException("Status de Agendamento Inválido");
    }
}
