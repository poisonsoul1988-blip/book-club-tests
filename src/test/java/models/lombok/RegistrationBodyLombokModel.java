package models.lombok;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
//@AllArgsConstructor
public class RegistrationBodyLombokModel {
    String username;
    String password;
}
