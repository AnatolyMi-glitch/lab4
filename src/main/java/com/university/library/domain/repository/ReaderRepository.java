package com.university.library.domain.repository;
import com.university.library.domain.model.Reader;
import java.util.List;
public interface ReaderRepository extends Repository<Reader, String> { List<Reader> findByLastName(String lastName); List<Reader> findActiveReaders(); }
