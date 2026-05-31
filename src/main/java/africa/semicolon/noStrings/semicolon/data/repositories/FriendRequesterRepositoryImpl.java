package africa.semicolon.noStrings.semicolon.data.repositories;

import africa.semicolon.noStrings.semicolon.data.enums.FriendRequestStatus;
import africa.semicolon.noStrings.semicolon.data.models.FriendRequester;

import java.util.List;

public class FriendRequesterRepositoryImpl implements FriendRequesterRepository{

    @Override
    public FriendRequester save(FriendRequester request) {
        return null;
    }

    @Override
    public FriendRequester findById(String id) {
        return null;
    }

    @Override
    public List<FriendRequester> findBySenderId(String senderId) {
        return List.of();
    }

    @Override
    public List<FriendRequester> findByReceiverId(String receiverId) {
        return List.of();
    }

    @Override
    public List<FriendRequester> findByStatus(FriendRequestStatus status) {
        return List.of();
    }

    @Override
    public FriendRequester findBySenderAndReceiver(String senderId, String receiverId) {
        return null;
    }

    @Override
    public void deleteById(String id) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public int count() {
        return 0;
    }
}
