package org.example;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class Order {

    private String orderId;
    private String status; // "ZREALIZOWANE", "W TRAKCIE", "ANULOWANE"
    private List<OrderItem> items;

// konstruktor, gettery, settery
}
