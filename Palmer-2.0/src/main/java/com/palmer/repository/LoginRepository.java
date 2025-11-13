package com.palmer.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.palmer.entidade.Login;

public interface LoginRepository extends JpaRepository<Login, Long> {
	Login findByEmail(String email);
}
