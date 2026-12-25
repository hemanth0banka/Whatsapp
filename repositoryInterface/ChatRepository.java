package repositoryInterface;
import dto.*;
public interface ChatRepository {
    void save(Chat chat);
    Chat findById(String id);
}
