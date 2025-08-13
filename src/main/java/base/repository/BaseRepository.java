package base.repository;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface BaseRepository <TYPE, ID> {

    void delete(ID id);
    Optional<TYPE> findById(ID id) throws SQLException;
    List<TYPE> findAll() throws Exception;
}
