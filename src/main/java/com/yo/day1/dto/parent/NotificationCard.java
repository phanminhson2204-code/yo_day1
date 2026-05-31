package com.yo.day1.dto.parent;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificationCard {
    public Long id;
    public String type;
    public String title;
    public String content;
    public Boolean isRead;
    public LocalDateTime createdAt;
}
