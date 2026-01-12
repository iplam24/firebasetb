package org.example.firebasetbao.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.firebasetbao.service.FCMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
@Tag(name = "Notification Controller", description = "API để gửi thông báo đẩy qua Firebase")
public class NotificationController {

    @Autowired
    private FCMService fcmService;

    @Operation(summary = "Gửi thông báo đẩy", description = "Gửi thông báo tới thiết bị cụ thể dựa trên token")
    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody Map<String, String> request) {
        String token = request.get("token");
        String title = request.get("title");
        String body = request.get("body");

        try {
            String response = fcmService.sendNotification(token, title, body);
            return ResponseEntity.ok("Notification sent successfully: " + response);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error sending notification: " + e.getMessage());
        }
    }
}
