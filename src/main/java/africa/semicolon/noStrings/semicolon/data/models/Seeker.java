package africa.semicolon.noStrings.semicolon.data.models;

import africa.semicolon.noStrings.semicolon.data.enums.Complexion;
import africa.semicolon.noStrings.semicolon.data.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class Seeker {
    private String id;
    private String name;
    private LocalDate dateOfBirth;
    private Gender gender;
    private String currentLocation;
    private int heightInCM;
    private Complexion complexion;


}
