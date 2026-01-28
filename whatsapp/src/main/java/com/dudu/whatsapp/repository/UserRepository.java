package com.dudu.whatsapp.repository;

import com.dudu.whatsapp.model.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
}
