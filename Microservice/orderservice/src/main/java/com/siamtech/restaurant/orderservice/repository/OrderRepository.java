package com.siamtech.restaurant.orderservice.repository;

import com.orderservice.orderservice.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository // Annotation لتحديد أن هذا interface هو Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // لا حاجة لكتابة أي كود! Spring Data JPA سيوفر التطبيق تلقائياً.
    // هذا الـ interface يرث (extends) جميع طرق CRUD الأساسية.
}