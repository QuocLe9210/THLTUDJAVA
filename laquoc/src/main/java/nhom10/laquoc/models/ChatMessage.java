package nhom10.laquoc.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ChatMessage {

    private String content;  // Nội dung tin nhắn
    private String sender;   // Tên người gửi
    private MessageType type;// Loại tin (CHAT, JOIN, LEAVE)

    public enum MessageType {
        CHAT,
        JOIN,
        LEAVE
    }
}
