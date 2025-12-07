package com.example.schoolmangementonetoone.DTO;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class AddressDTO {
    @NotNull(message = "Teacher Id must be filled")
    private Integer teacher_id;

    @NotEmpty(message = "Area must not be empty")
    private String area;

    @NotNull(message = "Building number must not be null")
    private Integer building_number;

    @NotEmpty(message = "Street must not be empty")
    private String street;


}
