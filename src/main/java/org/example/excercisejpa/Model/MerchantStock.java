package org.example.excercisejpa.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer  id;

    @NotNull(message = "productid can not be empty")
    @Column(columnDefinition = "int not null")
    private Integer productid;

    @NotNull(message = "merchantid can not be empty")
    @Column(columnDefinition = "int not null")
    private Integer merchantid;

    @NotNull(message = "Stock can not be empty")
//    @Min(value = 10,message = "Stock should be more then 10")
    @Column(columnDefinition = "int not null")
    private Integer stock;
}
