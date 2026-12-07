package org.example;

import org.example.Model.AuthorPersistent;
import org.example.Model.BookPersistent;
import org.example.soap.SoapMessages;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class LibraryEndpoint {
    private static final String NAMESPACE_URI = "http://example.com/book-web-service";

    private final LibraryService libraryService;

    public LibraryEndpoint(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBookRequest")
    @ResponsePayload
    public SoapMessages.GetBookResponse getBook(@RequestPayload SoapMessages.GetBookRequest request) {
        SoapMessages.GetBookResponse response = new SoapMessages.GetBookResponse();
        response.book = toSoapBook(libraryService.getBook(request.bookId));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createBookRequest")
    @ResponsePayload
    public SoapMessages.CreateBookResponse createBook(@RequestPayload SoapMessages.CreateBookRequest request) {
        BookPersistent book = libraryService.createBook(request.book.title, request.book.authorID);
        SoapMessages.CreateBookResponse response = new SoapMessages.CreateBookResponse();
        response.book = toSoapBook(book);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "updateBookRequest")
    @ResponsePayload
    public SoapMessages.UpdateBookResponse updateBook(@RequestPayload SoapMessages.UpdateBookRequest request) {
        BookPersistent book = libraryService.updateBook(
                request.bookId, request.book.title, request.book.authorID);
        SoapMessages.UpdateBookResponse response = new SoapMessages.UpdateBookResponse();
        response.book = toSoapBook(book);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteBookRequest")
    @ResponsePayload
    public SoapMessages.DeleteBookResponse deleteBook(@RequestPayload SoapMessages.DeleteBookRequest request) {
        libraryService.deleteBook(request.bookId);
        SoapMessages.DeleteBookResponse response = new SoapMessages.DeleteBookResponse();
        response.message = "Book deleted successfully";
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAuthorRequest")
    @ResponsePayload
    public SoapMessages.GetAuthorResponse getAuthor(@RequestPayload SoapMessages.GetAuthorRequest request) {
        SoapMessages.GetAuthorResponse response = new SoapMessages.GetAuthorResponse();
        response.author = toSoapAuthor(libraryService.getAuthor(request.authorId));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createAuthorRequest")
    @ResponsePayload
    public SoapMessages.CreateAuthorResponse createAuthor(
            @RequestPayload SoapMessages.CreateAuthorRequest request) {
        AuthorPersistent author = libraryService.createAuthor(request.author.name, request.author.surname);
        SoapMessages.CreateAuthorResponse response = new SoapMessages.CreateAuthorResponse();
        response.author = toSoapAuthor(author);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteAuthorRequest")
    @ResponsePayload
    public SoapMessages.DeleteAuthorResponse deleteAuthor(
            @RequestPayload SoapMessages.DeleteAuthorRequest request) {
        libraryService.deleteAuthor(request.authorId);
        SoapMessages.DeleteAuthorResponse response = new SoapMessages.DeleteAuthorResponse();
        response.message = "Author deleted successfully";
        return response;
    }

    private SoapMessages.Book toSoapBook(BookPersistent persistent) {
        SoapMessages.Book book = new SoapMessages.Book();
        book.id = persistent.getId();
        book.title = persistent.getTitle();
        book.authorID = persistent.getAuthor().getId();
        return book;
    }

    private SoapMessages.Author toSoapAuthor(AuthorPersistent persistent) {
        SoapMessages.Author author = new SoapMessages.Author();
        author.id = persistent.getId();
        author.name = persistent.getName();
        author.surname = persistent.getSurname();
        return author;
    }
}
