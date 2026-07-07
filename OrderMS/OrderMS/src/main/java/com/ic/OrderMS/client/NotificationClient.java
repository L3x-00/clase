package com.ic.OrderMS.client;

import com.ic.OrderMS.client.dto.EmailRequestDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
@RequiredArgsConstructor
@Slf4j
public class NotificationClient {

    private final RestTemplate restTemplate;

    @Value("${services.notification-ms.url}")
    private String notificationMsUrl;

    public void sendOrderConfirmationEmail(String to, String subject, String body) {
        String url = notificationMsUrl + "/api/emails/simple";
        log.info("Notificando a NotificationMS: POST {}", url);

        EmailRequestDTO request = new EmailRequestDTO(to, subject, body);

        try {
            restTemplate.postForObject(url, request, String.class);
            log.info("NotificationMS respondió OK para: {}", to);
        } catch (RestClientException e) {
            // Si NotificationMS falla (ej. sin credenciales de Gmail) o no está
            // levantado, no queremos que se caiga la creación de la orden.
            // Solo dejamos el error en el log.
            log.error("No se pudo notificar a NotificationMS: {}", e.getMessage());
        }
    }
}