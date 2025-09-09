package com.payment.PaymentController;

import com.payment.Service.PaymentService;
import com.payment.entities.Payment;
import com.razorpay.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    //http://localhost:8080/api/payments/create
    @PostMapping("/create")
    public ResponseEntity<String> createPayment(@RequestBody Payment payment) {
//        try {
//            Order order = paymentService.createOrder(payment);
//            return ResponseEntity.ok(order.toString());
//        } catch (Exception e) {
//            return ResponseEntity.status(500).body("Payment error: " + e.getMessage());
//        }
            try {
                Order order = paymentService.createOrder(payment);
                return new ResponseEntity<>(order.toString(), HttpStatus.OK);
            } catch (Exception e) {
                return new ResponseEntity<>("Payment error: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }
}
