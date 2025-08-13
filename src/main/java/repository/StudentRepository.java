package repository;

import base.repository.BaseRepository;
import model.Student;

public interface StudentRepository extends BaseRepository <Student, Integer> {
    void save(Student student);
    void update(Student student);
}
