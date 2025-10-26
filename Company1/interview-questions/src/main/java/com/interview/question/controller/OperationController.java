package com.interview.question.controller;

import com.interview.question.payload.RequestDto;
import com.interview.question.service.OperationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class OperationController {
    private final OperationService operationService;

    public OperationController(OperationService operationService) {
        this.operationService = operationService;
    }

    @PostMapping("/operation")
    public ResponseEntity<Map<String, Boolean>> operation(@RequestBody RequestDto requestDto) {
        boolean res = operationService.operation(requestDto);
        Map<String, Boolean> map = new HashMap<>();
        map.put("matchResult", res);
        return new ResponseEntity<>(map, HttpStatus.OK);
    }
}

/*
curl --location 'http://localhost:8080/api/operation' \
        --header 'Content-Type: application/json' \
        --data '{
        "input1": "TCS",
        "input2": "TCS Pvt Ltd"
        }'
*/