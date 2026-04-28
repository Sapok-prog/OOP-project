import java.util.Date;

public class Lesson {
    private LessonType type;
    private Date date;
    private String topic;

    public Lesson(LessonType type, Date date, String topic) {
        this.type = type;
        this.date = date;
        this.topic = topic;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "type=" + type +
                ", date=" + date +
                ", topic='" + topic + '\'' +
                '}';
    }

    public LessonType getType() { return type; }
    public void setType(LessonType type) { this.type = type; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
}