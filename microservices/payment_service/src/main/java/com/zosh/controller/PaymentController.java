package com.zosh.controller;

import com.razorpay.RazorpayException;
import com.zosh.domain.PaymentMethod; // ✅ Correct import
import com.zosh.model.PaymentOrder;
import com.zosh.payload.response.PaymentLinkResponse;
import com.zosh.payload.response.dto.BookingDTO;
import com.zosh.payload.response.dto.UserDTO;
import com.zosh.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService; // ✅ Should be final since using @RequiredArgsConstructor

    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
            @RequestBody BookingDTO booking,
            @RequestParam PaymentMethod paymentMethod
    ) throws RazorpayException {

        UserDTO user = new UserDTO();
        user.setFullName("Aniket");
        user.setEmail("ashok@gmail.com");
        user.setId(1L);

        PaymentLinkResponse res = paymentService.createOrder(user, booking, paymentMethod);

        return ResponseEntity.ok(res);
    }

    @GetMapping("/{paymentOrderId}") // ✅ Better to use GET for fetching by ID
    public ResponseEntity<PaymentOrder> getPaymentOrderById(
            @PathVariable Long paymentOrderId
    ) throws Exception {

        PaymentOrder res = paymentService.getPaymentOrderById(paymentOrderId);
        return ResponseEntity.ok(res);
    }

    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> proceedPayment(
            @RequestParam String paymentId,
            @RequestParam String paymentLinkId
    ) throws Exception {

        // ✅ Corrected variable name
        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentId(paymentLinkId);

        Boolean res = paymentService.proceedPayment(paymentOrder, paymentId, paymentLinkId);
        return ResponseEntity.ok(res);
    }
}
