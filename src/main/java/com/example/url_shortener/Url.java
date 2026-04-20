package com.example.url_shortener;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "urls")
public class Url {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String originalUrl;
    String shortCode;


}
