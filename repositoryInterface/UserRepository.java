package repositoryInterface;
import dto.*;
import java.util.*;

public interface UserRepository {
    void save(User user);
    void delete(String id);
    User findById(String id);
    User findByPhone(int phone);
    List<User> findByName(String name);
}
