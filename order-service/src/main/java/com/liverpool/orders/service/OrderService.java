package com.liverpool.orders.service;

import com.liverpool.orders.dto.OrderDTO;
import com.liverpool.orders.dto.OrderItemDTO;
import com.liverpool.orders.exception.ResourceNotFoundException;
import com.liverpool.orders.model.Order;
import com.liverpool.orders.model.OrderItem;
import com.liverpool.orders.model.OrderStatus;
import com.liverpool.orders.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class OrderService implements IOrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<Order> getOrdersByCustomerId(Long customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public Order createOrder(OrderDTO dto) {
        Order order = new Order();
        order.setCustomerId(dto.getCustomerId());

        for (OrderItemDTO itemDTO : dto.getItems()) {
            OrderItem item = new OrderItem(
                    itemDTO.getProductCode(),
                    itemDTO.getQuantity(),
                    itemDTO.getPrice());
            order.addItem(item);
        }

        return orderRepository.save(order);
    }

    public Order updateOrder(Long id, OrderDTO dto) {
        Order order = getOrderById(id);

        order.setCustomerId(dto.getCustomerId());

        if (dto.getStatus() != null && !dto.getStatus().isEmpty()) {
            try {
                order.setStatus(OrderStatus.valueOf(dto.getStatus().toUpperCase()));
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid order status: " + dto.getStatus() +
                        ". Valid values are: PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED");
            }
        }

        order.getItems().clear();
        for (OrderItemDTO itemDTO : dto.getItems()) {
            OrderItem item = new OrderItem(
                    itemDTO.getProductCode(),
                    itemDTO.getQuantity(),
                    itemDTO.getPrice());
            order.addItem(item);
        }

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order not found with id: " + id);
        }
        orderRepository.deleteById(id);
    }
}
