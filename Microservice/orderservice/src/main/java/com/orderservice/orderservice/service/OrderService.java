package com.orderservice.orderservice.service;

// =========== كل الـ Imports المطلوبة ===========
import com.orderservice.orderservice.models.Order;
import com.orderservice.orderservice.repository.OrderRepository; // استيراد الـ Repository
import java.awt.MenuItem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate; // استيراد RestTemplate

// استيراد الكلاسات للـ List و Optional
import java.util.List;
import java.util.Optional;
import org.springframework.web.client.RestClientException;
// ==============================================

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final RestTemplate restTemplate;

    private static final String MENU_SERVICE_URL = "http://localhost:8081/api/menu";

    public Order createOrder(Order order) {
        Order savedOrder = orderRepository.save(order);
        if (savedOrder.getMenuItemId() != null) {
            savedOrder = enrichOrderWithMenuDetails(savedOrder);
        }
        return savedOrder;
    }

    public Order getOrderById(Long orderId) {
        Optional<Order> order = orderRepository.findById(orderId);
        if (order.isEmpty()) {
            throw new RuntimeException("Order not found with id: " + orderId);
        }
        Order foundOrder = order.get();
        if (foundOrder.getMenuItemId() != null) {
            foundOrder = enrichOrderWithMenuDetails(foundOrder);
        }
        return foundOrder;
    }

    private Order enrichOrderWithMenuDetails(Order order) {
        try {
            String url = MENU_SERVICE_URL + "/" + order.getMenuItemId();
            MenuItem menuItem = restTemplate.getForObject(url, MenuItem.class);
            if (menuItem != null) {
                order.setMenuItemName(menuItem.getName());
                order.setMenuItemPrice(menuItem.getPrice());
            }
        } catch (RestClientException e) {
            order.setMenuItemName("Error fetching details");
            order.setMenuItemPrice(0.0);
        }
        return order;
    }

  
    
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = getOrderById(orderId);
        order.setStatus(status);
        return orderRepository.save(order);
    }

    public Order updateOrderStatus(Long id, String status) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public List<Order> getAllOrders() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
