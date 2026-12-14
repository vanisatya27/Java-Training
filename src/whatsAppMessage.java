public class whatsAppMessage {
    public static void main(String[] args) {
        // JVM calls main method
        whatsAppMessage obj = new whatsAppMessage();
        System.out.println(obj.sendMessage("Hi Vaani"));
        System.out.println(obj.sendMessage("Hi Vaani", "Available"));
        System.out.println(obj.sendMessage("Hi Vaani", true));
        System.out.println(obj.sendMessage("Hi Vaani", false));
        System.out.println(obj.countCharacters("Hi Vaani Satya"));
    }
    // Below: I have developed two overloading methods(sendMessage) with non-static and also with return type
    // --> with same names --> but variation in the arguments
    //Variation in datatype(means string),
    // variation in the length of the parameter(means below in first method: one string declared,
    // second method: Two string's variable declared

    public  String sendMessage(String chat) {
        return chat;
    }

    public  String sendMessage(String chat, String status) {
        return(chat + "-" +status);
    }

    public String sendMessage(String chat, boolean isRead) {
        if (isRead) {
            return(chat + "-"+"Read");
        }
        else {
            return(chat + "-"+"Delivered");
        }
    }
    public int countCharacters(String chat){
        return(chat.length());
    }


}

