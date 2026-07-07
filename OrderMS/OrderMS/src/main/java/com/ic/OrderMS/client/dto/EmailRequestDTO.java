package com.ic.OrderMS.client.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO para pedirle a NotificationMS que envíe un correo simple.
// Los nombres de los campos deben coincidir con lo que espera NotificationMS
// (to, subject, body).
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailRequestDTO {
    private String to;
    private String subject;
    private String body;
}