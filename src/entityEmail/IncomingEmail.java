package entityEmail;

public class IncomingEmail {
    String from;
    String to;
    String subject;
    String body;
    int attachmentCount;
    String receivedAt;

    public IncomingEmail(String from, String to, String subject, String body, int attachmentCount, String receivedAt) {
        this.from = from;
        this.to = to;
        this.subject = subject;
        this.body = body;
        this.attachmentCount = attachmentCount;
        this.receivedAt = receivedAt;
    }

    public IncomingEmail() {
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public int getAttachmentCount() {
        return attachmentCount;
    }

    public void setAttachmentCount(int attachmentCount) {
        this.attachmentCount = attachmentCount;
    }

    public String getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(String receivedAt) {
        this.receivedAt = receivedAt;
    }
}
