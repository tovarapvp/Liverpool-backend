package com.liverpool.orders.service;

import com.liverpool.orders.dto.OrderDTO;
import com.liverpool.orders.model.Order;

import java.util.List;

public interface IOrderService {

    List<Order> getAllOrders();

    Order getOrderById(Long id);

    List<Order> getOrdersByCustomerId(Long customerId);

    Order createOrder(OrderDTO dto);

    Order updateOrder(Long id, OrderDTO dto);

    void deleteOrder(Long id);
}
