package net.bank.cu.modules.conciliation.dto;

import java.math.BigDecimal;

public record ValidationRequest(
        BigDecimal balance
) {
}
