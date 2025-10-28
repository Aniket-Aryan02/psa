package com.zosh.repository;

import com.zosh.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> { //both UserRepository and JpaRepository both are interface and you know both are interface then we use extend keyword


}
