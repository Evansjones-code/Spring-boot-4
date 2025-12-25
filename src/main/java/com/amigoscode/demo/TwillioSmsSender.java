package com.amigoscode.demo;

public class TwillioSmsSender implements SmsSender {
    @Override
    public void send(String to) {
        System.out.println("TwilliooSmsSender");
        System.out.println("sending sms to " + to);

    }
}
