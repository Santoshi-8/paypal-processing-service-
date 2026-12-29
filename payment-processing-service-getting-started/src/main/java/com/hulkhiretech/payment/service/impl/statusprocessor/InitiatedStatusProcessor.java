package com.hulkhiretech.payment.service.impl.statusprocessor;
import lombok.extern.slf4j.Slf4j;
import com.hulkhiretech.payment.service.interfaces.TxnStatusProcessor;
import org.springframework.stereotype.Service;

@Slf4j
@Service

public class InitiatedStatusProcessor implements TxnStatusProcessor {

    @Override
    public String ProcessStatus(){
        log.info("Processing Status at InitiatedStatusProcessor ");
        return ("Transaction Status: INITIATED - InitiatedStatusProcessor ");
    }


}
