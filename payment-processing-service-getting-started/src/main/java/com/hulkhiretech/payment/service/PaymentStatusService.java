package com.hulkhiretech.payment.service;
import com.hulkhiretech.payment.service.factory.TxnStatusFactory;
import com.hulkhiretech.payment.service.interfaces.TxnStatusProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;
@RequiredArgsConstructor
@Slf4j
@Service


  public class  PaymentStatusService {
    private final TxnStatusFactory txnStatusFactory;
    public String ProcessStatus(String status){
        log.info("Processing Status in PaymentStatusService:{}", status);
        TxnStatusProcessor txnStatusProcessor= txnStatusFactory.getStatusProcessor(status);
             String response = txnStatusProcessor.ProcessStatus();

        log.info("Response from {} : {}", txnStatusProcessor.getClass().getSimpleName(),response);
        return response;
    }


}



