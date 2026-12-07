package org.example;

import org.springframework.data.jpa.repository.JpaRepository;

import org.example.Model.AuthorPersistent;

public interface AuthorRepository extends JpaRepository<AuthorPersistent, Long> {

}
