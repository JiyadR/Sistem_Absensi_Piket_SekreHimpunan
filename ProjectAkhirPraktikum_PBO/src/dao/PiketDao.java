package dao;

import java.util.List;
import model.Piket;

public interface PiketDao {

    void insert(Piket piket);
    void update(Piket piket);
    void delete(int id);
    List<Piket> getAll();
}
