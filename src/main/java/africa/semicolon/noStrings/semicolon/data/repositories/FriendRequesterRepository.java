package africa.semicolon.noStrings.semicolon.data.repositories;

import africa.semicolon.noStrings.semicolon.data.enums.FriendRequestStatus;
import africa.semicolon.noStrings.semicolon.data.models.FriendRequester;

import java.util.List;

public interface FriendRequesterRepository {
    FriendRequester save(FriendRequester request);
    FriendRequester findById(String id);
    List<FriendRequester> findBySenderId(String senderId);
    List<FriendRequester> findByReceiverId(String receiverId);
    List<FriendRequester> findByStatus(FriendRequestStatus status);
    FriendRequester findBySenderAndReceiver(String senderId, String receiverId);
    void deleteById(String id);
    void deleteAll();
    int count();
}
