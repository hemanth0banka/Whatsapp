# WhatsApp Messaging LLD — Design Notes

## Domain model

- **User** represents a registered participant.
- **Chat** is the common abstraction for conversations and owns member IDs and message collections.
- **PersonalChat** and **GroupChat** specialize the conversation type.
- **Message** is the common abstraction for messages.
- **Text** and **Image** specialize message content.
- **ChatRepository** and **UserRepository** define storage contracts; in-memory classes provide the current implementations.

## Service responsibilities

| Service | Responsibility |
|---|---|
| `UserService` | Register users and retrieve users |
| `ChatService` | Retrieve chats and create personal chats |
| `GroupService` | Add/remove group members and change group names with admin checks |

## Group member addition

1. Retrieve the chat using `ChatService`.
2. Reject the operation if the chat is not a `GroupChat`.
3. Check that the requesting user is a group admin.
4. Verify the new member exists through `UserService`.
5. Add the new member to the group.

Removal and group-name changes similarly check the group type and admin permission before changing the group.

## Storage boundary

Services depend on repository interfaces rather than directly depending on a specific database. The current concrete implementations store objects in memory. This demonstrates a replaceable storage boundary, but no database-backed implementation is included.

## Important implementation boundaries

- This is a domain/service design exercise, not a deployed WhatsApp clone.
- There is no network transport, WebSocket layer, message queue, push notification, or persistence layer.
- A production implementation would need authentication, authorization at every relevant use case, durable message storage, delivery acknowledgements, retry/idempotency rules, ordering guarantees, and concurrency controls.
