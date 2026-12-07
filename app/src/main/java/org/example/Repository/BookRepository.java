package org.example;

import org.springframework.data.jpa.repository.JpaRepository;

import org.example.Model.BookPersistent;

public interface BookRepository extends JpaRepository<BookPersistent, Long> {

}
