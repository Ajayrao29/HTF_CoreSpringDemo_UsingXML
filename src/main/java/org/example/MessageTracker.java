package org.example;

public class MessageTracker {
    private NotificationService notificationService;

    public MessageTracker(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public MessageTracker(){
    }

    public void setNotificationService(NotificationService notificationService){
        this.notificationService = notificationService;
    }

    public void sendMessage(String message){
        System.out.println("Sending message: "+message);
        notificationService.sendNotification(message);
    }

}
