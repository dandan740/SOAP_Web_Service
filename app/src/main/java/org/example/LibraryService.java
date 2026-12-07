package org.example;

import org.example.Model.AuthorPersistent;
import org.example.Model.BookPersistent;
import org.example.AuthorRepository;
import org.example.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class LibraryService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public LibraryService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public AuthorPersistent getAuthor(long authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new IllegalArgumentException("Author not found: " + authorId));
    }

    @Transactional(readOnly = true)
    public BookPersistent getBook(long bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));
    }

    public BookPersistent createBook(String title, long authorId) {
        validateNonBlank(title, "title");
        BookPersistent book = new BookPersistent();
        book.setTitle(title);
        book.setAuthor(getAuthor(authorId));
        return bookRepository.save(book);
    }

    public BookPersistent updateBook(long bookId, String title, long authorId) {
        validateNonBlank(title, "title");
        BookPersistent book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));
        book.setTitle(title);
        book.setAuthor(getAuthor(authorId));
        return bookRepository.save(book);
    }

    public void deleteBook(long bookId) {
        if (!bookRepository.existsById(bookId)) {
            throw new IllegalArgumentException("Book not found: " + bookId);
        }
        bookRepository.deleteById(bookId);
    }

    public AuthorPersistent createAuthor(String name, String surname) {
        validateSingleWord(name, "name");
        validateSingleWord(surname, "surname");
        AuthorPersistent author = new AuthorPersistent();
        author.setName(name);
        author.setSurname(surname);
        return authorRepository.save(author);
    }

    public void deleteAuthor(long authorId) {
        if (!authorRepository.existsById(authorId)) {
            throw new IllegalArgumentException("Author not found: " + authorId);
        }
        authorRepository.deleteById(authorId);
    }

    private void validateNonBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
    }

    private void validateSingleWord(String value, String field) {
        validateNonBlank(value, field);
        if (value.trim().matches(".*\\s+.*")) {
            throw new IllegalArgumentException(field + " must contain a single word");
        }
    }
}
