package africa.semicolon.noStrings.semicolon.data.models;

import africa.semicolon.noStrings.semicolon.data.enums.BodyType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Profile {
    private String id;
    private String seekerId;
    private String occupation;
    private String bio;
    private String education;
    private List<String> interests = new ArrayList<>();
    private String religion;
    private BodyType bodyType;
}
