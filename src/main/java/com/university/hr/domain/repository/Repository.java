package com.university.hr.domain.repository;

import java.util.List;
import java.util.Optional;

public interface Repository<T, ID> {
    Optional<T> findById(ID id);
    List<T> findAll();
    void save(T aggregate);
    void delete(T aggregate);
    boolean existsById(ID id);
}
