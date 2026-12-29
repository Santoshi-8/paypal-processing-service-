package com.hulkhiretech.payment.controller;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.json.JsonMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import static javax.print.attribute.standard.ReferenceUriSchemesSupported.HTTP;


@RequiredArgsConstructor
@RestController

public class AdditionController {
    private final ObjectMapper jacksonmapper;
	
	private Logger logger = LoggerFactory.getLogger(AdditionController.class);
   @GetMapping("/add")
    public int add(@RequestParam int val1, @RequestParam int val2) {
        logger.info("val1:{}|val2:{}", val1, val2);
        int sumResult = val1 + val2;
        logger.info("sumResult:{}", sumResult);
        return sumResult;
    }

    // 1. Required header (returns 400 Bad Request if missing)
    @PostMapping("/data")
    public ResponseEntity<String> getData(@RequestHeader("my-header") String customHeader,
                                  @RequestBody converter anything ) throws JsonProcessingException {
     //  converter convert = jacksonmapper.readValue(anything, converter.class);
        String responseString= "with response entity";

           return  ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .header("my-response-header","my-response-value")
                .body(responseString);



    }
}
