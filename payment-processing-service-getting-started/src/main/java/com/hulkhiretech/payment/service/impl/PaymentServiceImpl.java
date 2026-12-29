package com.hulkhiretech.payment.service.impl; // <-- Make sure this matches your exact folder!

import com.hulkhiretech.payment.service.PaymentStatusService;
import com.hulkhiretech.payment.service.interfaces.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentStatusService StatusService;

    @Override
    public String createPayment() {
        log.info("Processing payment");
        //String status = "CREATED";
         // String status = "INITIATED";
        String status = "PENDING";
        //String status = "APPROVED";
        //String status = "SUCCESS";
       // String status = "FAILED";


        String response = StatusService.ProcessStatus(status);
       log.info("Response from PaymentStatusService: {}", response);
        return response;
    }
}
