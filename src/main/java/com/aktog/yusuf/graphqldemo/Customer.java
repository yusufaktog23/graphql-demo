package com.aktog.yusuf.graphqldemo;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
@AllArgsConstructor(staticName = "create")
public class Customer {

    private Integer id;
    private Integer age;
    private String name;
    private String address;
    private String email;
}
