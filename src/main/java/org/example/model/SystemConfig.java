package org.example.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("Cyber Center Ha npoi")
    private String branchName;

    @Value("08:00 AM")
    private String openingHour;

    public void showInfo() {
        System.out.println("chi nhanh: " + branchName);
        System.out.println("gio mo cua: " + openingHour);
    }
}