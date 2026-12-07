package org.example.soap;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

public final class SoapMessages {
    public static final String NAMESPACE = "http://example.com/book-web-service";

    private SoapMessages() {
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "Author", namespace = NAMESPACE, propOrder = {"id", "name", "surname"})
    public static class Author {
        @XmlElement(namespace = NAMESPACE)
        public Long id;
        @XmlElement(namespace = NAMESPACE, required = true)
        public String name;
        @XmlElement(namespace = NAMESPACE, required = true)
        public String surname;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "Book", namespace = NAMESPACE, propOrder = {"id", "title", "authorID"})
    public static class Book {
        @XmlElement(namespace = NAMESPACE)
        public Long id;
        @XmlElement(namespace = NAMESPACE, required = true)
        public String title;
        @XmlElement(name = "authorID", namespace = NAMESPACE, required = true)
        public Long authorID;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"bookId"})
    @XmlRootElement(name = "getBookRequest", namespace = NAMESPACE)
    public static class GetBookRequest {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Long bookId;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"book"})
    @XmlRootElement(name = "getBookResponse", namespace = NAMESPACE)
    public static class GetBookResponse {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Book book;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"book"})
    @XmlRootElement(name = "createBookRequest", namespace = NAMESPACE)
    public static class CreateBookRequest {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Book book;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"book"})
    @XmlRootElement(name = "createBookResponse", namespace = NAMESPACE)
    public static class CreateBookResponse {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Book book;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"bookId", "book"})
    @XmlRootElement(name = "updateBookRequest", namespace = NAMESPACE)
    public static class UpdateBookRequest {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Long bookId;
        @XmlElement(namespace = NAMESPACE, required = true)
        public Book book;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"book"})
    @XmlRootElement(name = "updateBookResponse", namespace = NAMESPACE)
    public static class UpdateBookResponse {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Book book;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"bookId"})
    @XmlRootElement(name = "deleteBookRequest", namespace = NAMESPACE)
    public static class DeleteBookRequest {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Long bookId;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"message"})
    @XmlRootElement(name = "deleteBookResponse", namespace = NAMESPACE)
    public static class DeleteBookResponse {
        @XmlElement(namespace = NAMESPACE, required = true)
        public String message;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"authorId"})
    @XmlRootElement(name = "getAuthorRequest", namespace = NAMESPACE)
    public static class GetAuthorRequest {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Long authorId;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"author"})
    @XmlRootElement(name = "getAuthorResponse", namespace = NAMESPACE)
    public static class GetAuthorResponse {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Author author;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"author"})
    @XmlRootElement(name = "createAuthorRequest", namespace = NAMESPACE)
    public static class CreateAuthorRequest {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Author author;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"author"})
    @XmlRootElement(name = "createAuthorResponse", namespace = NAMESPACE)
    public static class CreateAuthorResponse {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Author author;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"authorId"})
    @XmlRootElement(name = "deleteAuthorRequest", namespace = NAMESPACE)
    public static class DeleteAuthorRequest {
        @XmlElement(namespace = NAMESPACE, required = true)
        public Long authorId;
    }

    @XmlAccessorType(XmlAccessType.FIELD)
    @XmlType(name = "", propOrder = {"message"})
    @XmlRootElement(name = "deleteAuthorResponse", namespace = NAMESPACE)
    public static class DeleteAuthorResponse {
        @XmlElement(namespace = NAMESPACE, required = true)
        public String message;
    }
}
