package org.example.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.example.enums.OperationType;
import org.example.enums.PaymentType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static lombok.AccessLevel.PRIVATE;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = PRIVATE)
public class TransactionEvent {
    BigDecimal amount;
    Long accountId;
    PaymentType paymentType;
    OperationType operation;
    LocalDateTime timestamp;
}
