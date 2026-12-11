package com.acme.bookmanagement.book;
import com.acme.bookmanagement.common.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service @Transactional
public class BookService {
 private final BookRepository repo;
 public BookService(BookRepository repo){this.repo=repo;}
 public Book create(BookRequest r){if(repo.existsByIsbn(r.isbn())) throw new ConflictException("A book with this ISBN already exists"); Book b=new Book(r.title(),r.author(),r.isbn(),r.price()); if(r.status()!=null) b.update(r.title(),r.author(),r.isbn(),r.price(),r.status()); return repo.save(b);}
 @Transactional(readOnly=true) public Page<Book> findAll(int page,int size){if(page<0) throw new IllegalArgumentException("page must be zero or greater"); if(size<1||size>100) throw new IllegalArgumentException("size must be between 1 and 100"); return repo.findAll(PageRequest.of(page,size,Sort.by("id").descending()));}
 @Transactional(readOnly=true) public Book findById(Long id){return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Book not found: "+id));}
 public Book update(Long id,BookRequest r){Book b=findById(id); if(repo.existsByIsbnAndIdNot(r.isbn(),id)) throw new ConflictException("Another book already uses this ISBN"); b.update(r.title(),r.author(),r.isbn(),r.price(),r.status()==null?b.getStatus():r.status()); return repo.save(b);}
 public void delete(Long id){repo.delete(findById(id));}
}
