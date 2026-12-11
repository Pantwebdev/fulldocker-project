package com.acme.bookmanagement.book;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/v1/books")
public class BookController {
 private final BookService service;
 public BookController(BookService service){this.service=service;}
 @PostMapping public ResponseEntity<Book> create(@Valid @RequestBody BookRequest r){return ResponseEntity.status(HttpStatus.CREATED).body(service.create(r));}
 @GetMapping public Page<Book> findAll(@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="20") int size){return service.findAll(page,size);}
 @GetMapping("/{id}") public Book findById(@PathVariable Long id){return service.findById(id);}
 @PutMapping("/{id}") public Book update(@PathVariable Long id,@Valid @RequestBody BookRequest r){return service.update(id,r);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){service.delete(id);return ResponseEntity.noContent().build();}
}
