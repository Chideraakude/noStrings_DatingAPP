package africa.semicolon.noStrings.semicolon.data.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class ChatMessage {
    private String id;
    private String senderId;
    private String receiverId;
    private String messageContent;
    private LocalDateTime sentAt;
    private boolean isRead;

}
