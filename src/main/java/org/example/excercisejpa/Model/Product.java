package org.example.excercisejpa.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty(message = "Name can not be empty")
    @Size(min=4,message = "Name should be more than 4")
    @Column(columnDefinition = "varchar(100) not null")
    private String name;
    @NotNull
    @PositiveOrZero(message = "price can not be negative")
    @Column(columnDefinition = "int not null check( price >= 0)")
    private Integer price;
    @NotNull(message = "CategorylD can not be empty")
    @Column(columnDefinition = "int not null")
    private Integer categorylD;

    //new attribute
    @PositiveOrZero(message = "sales count can not be negative")
    @Column(columnDefinition = "int not null check( salescount >= 0)")
    private Integer salescount;

}
