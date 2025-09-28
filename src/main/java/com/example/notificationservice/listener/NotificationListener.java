package com.example.notificationservice.listener;

import com.example.notificationservice.dto.EventDTO;
import com.example.notificationservice.dto.NotificationDTO;
import com.example.notificationservice.service.NotificationService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {

    private final NotificationService notificationService;

    public NotificationListener(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RabbitListener(queues = "notification-queue")
    public void receiveMessage(EventDTO event) {
        // Преобразуем EventDTO в NotificationDTO
        NotificationDTO dto = new NotificationDTO(
                event.getType(),
                event.getMessage(),
                event.getRecipient()
        );

        notificationService.saveNotification(dto);

        System.out.println("Received message from queue: " + event);
    }
}
