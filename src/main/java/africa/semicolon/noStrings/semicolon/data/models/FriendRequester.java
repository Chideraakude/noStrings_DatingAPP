package africa.semicolon.noStrings.semicolon.data.models;

import africa.semicolon.noStrings.semicolon.data.enums.FriendRequestStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class FriendRequester {
    private String id;
    private Seeker sender;
    private Seeker receiver;
    private FriendRequestStatus status;
    private LocalDateTime createdAt;
}
