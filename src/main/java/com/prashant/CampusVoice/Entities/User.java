package com.prashant.CampusVoice.Entities;

import jakarta.persistence.Entity;

@Entity
public class User {
    private Long id;
    private String name;
    private String email;
    private String password_hash;
    private String role;
    private Long department_id;
    private Long authority_level_id;

}
