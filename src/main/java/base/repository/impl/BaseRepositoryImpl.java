package base.repository.impl;

import DBUtil.DBUtil;
import base.repository.BaseRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public abstract class BaseRepositoryImpl<TYPE,ID> implements BaseRepository <TYPE, ID> {

DBUtil dbUtil = new DBUtil();
    public abstract String getTableName();

    @Override
    public void delete(ID id) {
        String sql = "DELETE from " + getTableName() + " where id = ?";
        dbUtil.updateQuery(sql, id);
    }

    @Override
    public Optional<TYPE> findById(ID id) throws SQLException {
        return Optional.empty();
    }

    @Override
    public List<TYPE> findAll() throws Exception {
        return List.of();
    }
}
