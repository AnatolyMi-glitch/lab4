package com.university.library.domain.repository;
import java.util.*;
public interface Repository<T, ID> { Optional<T> findById(ID id); List<T> findAll(); void save(T aggregate); void delete(T aggregate); boolean existsById(ID id); }
