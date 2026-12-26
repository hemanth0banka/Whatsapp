# Interview Guide — WhatsApp Messaging LLD

Use this document to explain the domain model and discuss trade-offs. The implementation is an in-memory LLD exercise; it is not a real-time messaging service.

## A concise project introduction

"This Java project models the core domain of a messaging application: users, personal and group chats, messages, membership, and group administration. It uses common abstractions for chats and messages, repository interfaces for storage boundaries, and service-level checks for group administration."

## Where to start in the code

1. `dto/Chat.java` — shared conversation state and membership behavior.
2. `dto/PersonalChat.java` and `dto/GroupChat.java` — specialized chat types.
3. `dto/Message.java` — common message state.
4. `dto/Text.java` and `dto/Image.java` — specialized message types.
5. `service/ChatService.java` — personal chat creation and chat lookup.
6. `service/GroupService.java` — group administration use cases and admin checks.
7. `repositoryInterface/ChatRepository.java` and the `repository/` directory — storage contract and current in-memory implementation.

## Questions worth preparing for

### Why is Chat abstract?

Personal and group conversations share an ID, members, and message collection. A common abstraction captures that shared state while allowing specialized chat types.

### Why are PersonalChat and GroupChat separate?

They represent different conversation rules. Group conversations have administrative behavior such as adding/removing members and changing the group name.

### Why use a repository interface?

It separates service-level use cases from the concrete storage implementation. The current implementation is in-memory; a different implementation could later use persistent storage without making services depend directly on a database API.

### How is group administration protected?

The current GroupService checks that the target chat is a group and that the acting user is an admin before applying administrative changes. Adding a member also verifies that the user exists through UserService.

### What does encapsulation achieve here?

Chat and Message keep their state private and expose unmodifiable collection views for selected collections. This reduces direct external mutation of internal collections.

### Does this implement WhatsApp-style real-time delivery?

No. It models domain objects and selected service operations. It does not implement sockets, message transport, persistence, push notifications, end-to-end encryption, or a complete delivery/read lifecycle.

### How would you evolve this design?

Discuss message persistence, authentication and authorization, WebSocket or other transport, message ordering, delivery acknowledgements, retries, idempotency, group membership consistency, media storage, and end-to-end encryption. Distinguish future design ideas from implemented features.

## Be ready to discuss limitations honestly

- Repository implementations are in-memory.
- There is no API server, UI, socket transport, or real-time delivery.
- Message creation and delivery/read status flows are not complete.
- Authentication and production-grade authorization are outside the current scope.
- There is no automated test suite in the current repository.

## A useful walkthrough

Explain how a personal chat is created, how a group is retrieved, and how an admin adds a member. Then discuss what changes when two users attempt membership changes concurrently and how persistent storage and authorization would be handled in a real service.
