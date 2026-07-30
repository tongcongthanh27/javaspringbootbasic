package org.example.springboot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "product_offerings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductOfferings implements Serializable {
    @Id
    @Column(name ="id")
    private Long id;

    @Column(name ="name")
    private String name;

    @Column(name ="price")
    private Long price;

    @Column(name ="color")
    private String color;
}
