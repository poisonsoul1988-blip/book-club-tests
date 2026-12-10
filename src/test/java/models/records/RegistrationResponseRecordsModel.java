package models.records;

public record RegistrationResponseRecordsModel(String username, String password,
                                               String firstName, String lastName,
                                               String email, String remoteAddr) { }
