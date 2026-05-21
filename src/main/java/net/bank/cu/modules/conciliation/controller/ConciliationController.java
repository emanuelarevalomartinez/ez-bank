package net.bank.cu.modules.conciliation.controller;


import net.bank.cu.modules.conciliation.dto.ValidationRequest;
import net.bank.cu.modules.conciliation.dto.ValidationResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/validate")
public class ConciliationController {

    @PostMapping("/balance")
    public ResponseEntity<ValidationResponse> validateBalance(@RequestBody ValidationRequest request) {

        BigDecimal expectedBalance = new BigDecimal("1000.00");
        boolean isMath = request.balance().compareTo(expectedBalance) == 0;
        return ResponseEntity.ok(new ValidationResponse(isMath));
    }

}
