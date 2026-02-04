package com.tienda.user.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.tienda.user.model.User;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends MongoRepository<User, String> {
   Optional<User> findByEmail(String email);
    Optional<User> findById(String id);
    boolean existsByEmail(String email);
}
