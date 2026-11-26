package com.project.model;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Getter
@Setter
public class User {
    private Long id;
    @NonNull
    private String email;
    @NonNull
    private String hashedPassword;
}
