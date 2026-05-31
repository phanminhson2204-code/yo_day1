package com.yo.day1.dto.parent;

import lombok.Data;

import java.util.List;

@Data
public class ParentDashboarResponse {
    private Long parentId;
    private String parentName;
    private String username;
    private List<StudentCard> students;
    private List<InvoiceCard> invoices;
    private List<NotificationCard> notifications;
}
