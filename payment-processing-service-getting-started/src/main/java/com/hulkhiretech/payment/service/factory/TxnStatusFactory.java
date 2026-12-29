package com.hulkhiretech.payment.service.factory;
import com.hulkhiretech.payment.service.impl.statusprocessor.*;
import com.hulkhiretech.payment.service.interfaces.TxnStatusProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;



@RequiredArgsConstructor
@Component

public class TxnStatusFactory {
 private final ApplicationContext appContext;
    public TxnStatusProcessor getStatusProcessor(String status) {
        if (status == null){
            throw new IllegalArgumentException("Status must mot be null");
        }
        switch (status.toUpperCase().trim()) {
            case "CREATED" :
                return appContext.getBean (CreatedStatusProcessor.class);
                case "INITIATED" :
                return appContext.getBean (InitiatedStatusProcessor.class);
                case "PENDING" :
                return appContext.getBean (PendingStatusProcessor.class);
                case "APPROVED" :
                return appContext.getBean (ApprovedStatusProcessor.class);
                case "SUCCESS" :
                return appContext.getBean (SuccessStatusProcessor.class);
                case "FAILED" :
                return appContext.getBean (FailedStatusProcessor.class);
            default:
                throw new IllegalArgumentException("Invalid Status :" +status);

        }
    }
}
