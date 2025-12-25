package com.amigoscode.demo;

public class WhatsAppSmsSender implements SmsSender {
    @Override
    public void send(String to) {
        System.out.println("WhatsAppSmsSender");
        System.out.println("WhatsAppSmsSender sending to " + to);
    }
}
