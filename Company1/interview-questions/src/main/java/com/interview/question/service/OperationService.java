package com.interview.question.service;

import com.interview.question.payload.RequestDto;
import org.springframework.stereotype.Service;

@Service
public class OperationService {
    public boolean operation(RequestDto requestDto) {
        if (requestDto == null || isBlank(requestDto.getInput1()) || isBlank(requestDto.getInput2())) {
            return false;
        }
        String input1 = normalize(requestDto.getInput1());
        String input2 = normalize(requestDto.getInput2());
        if (input1.isEmpty() || input2.isEmpty()) {
            return false;
        }
        return input2.equals(input1);
    }

    private String normalize(String str) {
        return str.replaceAll("(?i)pvt", "")
                .replaceAll("(?i)ltd", "")
                .replaceAll("\\s+", "");
    }

    private boolean isBlank(String str) {
        return str == null || str.trim().isEmpty();
    }
}
