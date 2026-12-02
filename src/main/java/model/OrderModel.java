package model;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderModel {
    private String firstName;
    private String lastName;
    private String address;
    private int metroStation;//в требованиях стоит строка, в примере - число, решил оставить число, а так баг
    private String phone;
    private int rentTime;
    private String deliveryDate;
    private String comment;
    private String[] color;
}