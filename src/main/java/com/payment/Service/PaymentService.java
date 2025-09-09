package com.payment.Service;

import com.payment.Repository.PaymentRepository;
import com.payment.entities.Payment;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final RazorpayClient razorpayClient;

    public PaymentService(
            PaymentRepository paymentRepository,
            @Value("${razorpay.key}") String key,
            @Value("${razorpay.secret}") String secret
    ) {
        this.paymentRepository = paymentRepository;
        try {
            this.razorpayClient = new RazorpayClient(key, secret);
        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to initialize Razorpay client", e);
        }
    }

    public Order createOrder(Payment payment) throws Exception {
        paymentRepository.save(payment);

        JSONObject options = new JSONObject();
        options.put("amount", payment.getAmount() * 100); // Convert to paise
        options.put("currency", "INR");
        options.put("receipt", "order_rcptid_" + payment.getId());
        options.put("payment_capture", 1);

        return razorpayClient.orders.create(options);
    }
}

