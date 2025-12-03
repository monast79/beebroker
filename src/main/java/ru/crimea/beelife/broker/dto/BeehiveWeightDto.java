package ru.crimea.beelife.broker.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.sql.Date;

@EqualsAndHashCode(callSuper = true)
@Data
@ToString
public class BeehiveWeightDto extends BaseDto {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Long beehiveId;
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Double weight;
}
