# WhatsApp Messaging LLD

A Java low-level design exercise for modelling one-to-one and group conversations, users, messages, membership, and group administration.

> **Scope:** This repository focuses on domain modelling and service-level behavior. It is an in-memory LLD exercise, not a production messaging application. It does not currently provide networking, a UI, database persistence, or real-time message delivery.

## What the design covers

- **Users:** user registration and lookup through a repository contract.
- **Chats:** a common abstract `Chat` model with personal and group chat types.
- **Messages:** an abstract message model with text and image message types.
- **Membership:** adding, removing, and checking chat members.
- **Group administration:** admin-authorized member management and group-name changes.
- **Repository contracts:** interfaces for chat and user storage, with in-memory implementations.

## Object model

```mermaid
classDiagram
    class Chat {
      <<abstract>>
      id
      members
      messages
      addMember()
      removeMember()
    }
    class PersonalChat
    class GroupChat
    Chat <|-- PersonalChat
    Chat <|-- GroupChat

    class Message {
      <<abstract>>
      id
      timestamp
      sender
      chat
      type
    }
    class Text
    class Image
    Message <|-- Text
    Message <|-- Image

    class User
    User "many" --> "many" Chat : participates in
    Chat "1" --> "many" Message : contains
```

## Design concepts

| Concept | Where it appears | Why it is used |
|---|---|---|
| Abstraction and inheritance | `Chat` → `PersonalChat`, `GroupChat`; `Message` → `Text`, `Image` | Models shared state and behavior while allowing specialized chat/message types. |
| Repository pattern | `ChatRepository`, `UserRepository` | Separates service logic from storage implementation. |
| Dependency injection | `ChatService`, `GroupService` constructors | Makes service dependencies explicit. |
| Encapsulation | Private chat/message state and unmodifiable collection views | Restricts direct mutation of internal collections. |
| Authorization checks | `GroupService` | Restricts group administration operations to group admins. |

## Project structure

```text
.
├── dto/                 # User, Chat, PersonalChat, GroupChat, Message, Text, Image
├── enums/               # Message type and status
├── repository/          # In-memory repository implementations
├── repositoryInterface/ # Repository contracts
└── service/             # User, chat, and group use cases
```

## Example group-management flow

1. Load the chat by its ID.
2. Verify that it is a group chat.
3. Verify that the acting user is an administrator.
4. For adding a member, verify that the user exists.
5. Apply the membership or group-name change.

## Current limitations

- The repositories are in-memory; there is no database or durable storage.
- There is no socket server, API layer, push notification, or real-time delivery mechanism.
- Message delivery/read status is represented in the domain model but a complete delivery lifecycle is not implemented.
- Authentication and production-grade authorization are outside the current scope.
- Automated tests and a runnable application entry point are not included yet.

## Reviewing the code

Start with `dto/Chat.java` and `dto/Message.java` for the domain model, then review `service/GroupService.java` for group-administration rules and `repositoryInterface/` for the storage boundary.

## Future improvements

1. Add tests for personal/group chat creation, membership rules, and admin authorization.
2. Complete message creation and status-transition use cases.
3. Add a build tool and runnable demo.
4. Add persistent repository implementations.
5. Define delivery, retry, ordering, and concurrency behavior before adding real-time transport.

## Documentation

- [Architecture and design notes](docs/architecture.md)
- [Interview guide](docs/interview-guide.md)
