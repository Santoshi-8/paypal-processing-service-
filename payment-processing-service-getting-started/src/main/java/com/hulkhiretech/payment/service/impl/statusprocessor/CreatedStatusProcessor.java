package com.hulkhiretech.payment.service.impl.statusprocessor;

import com.hulkhiretech.payment.service.interfaces.TxnStatusProcessor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.logging.Log;
import org.springframework.stereotype.Service;

@Slf4j

@Service
public class CreatedStatusProcessor implements TxnStatusProcessor {


    @Override
    public String ProcessStatus(){
        log.info("Processing Status at CreatedStatusProcessor ");
        return ("Transaction Status: CREATED - createdStatusProcessor ");
    }

}
