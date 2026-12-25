package service;
import dto.*;

public class GroupService {
    private ChatService chatService;
    private UserService userService;

    public GroupService(ChatService chatService,
            UserService userService) {
        this.chatService = chatService;
        this.userService = userService;
    }

    public void addMember(String chatId,
            String adminId,
            String newMemberId) {

        Chat chat = chatService.getById(chatId);

        if (!(chat instanceof GroupChat)) {
            throw new IllegalArgumentException(
                    "This is not a group chat");
        }

        GroupChat group = (GroupChat) chat;

        if (!group.isAdmin(adminId)) {
            throw new IllegalArgumentException(
                    "Only admins can add members");
        }

        userService.getUser(newMemberId);
        group.addMember(newMemberId);
    }

    public void removeMember(String chatId,
            String adminId,
            String memberId) {

        Chat chat = chatService.getById(chatId);

        if (!(chat instanceof GroupChat)) {
            throw new IllegalArgumentException(
                    "This is not a group chat");
        }

        GroupChat group = (GroupChat) chat;

        if (!group.isAdmin(adminId)) {
            throw new IllegalArgumentException(
                    "Only admins can remove members");
        }

        if (!group.isMember(memberId)) {
            throw new IllegalArgumentException(
                    "User is not a group member");
        }

        group.removeMember(memberId);
    }

    public void changeGroupName(String chatId,
            String adminId,
            String newName) {

        Chat chat = chatService.getById(chatId);

        if (!(chat instanceof GroupChat)) {
            throw new IllegalArgumentException(
                    "This is not a group chat");
        }

        GroupChat group = (GroupChat) chat;

        if (!group.isAdmin(adminId)) {
            throw new IllegalArgumentException(
                    "Only admins can change the group name");
        }

        group.setName(newName);
    }
}
