package com.acme.bookmanagement.book;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
@Entity @Table(name="books", uniqueConstraints=@UniqueConstraint(name="uk_books_isbn", columnNames="isbn"))
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,length=180) private String title;
 @Column(nullable=false,length=120) private String author;
 @Column(nullable=false,length=20,unique=true) private String isbn;
 @Column(nullable=false,precision=10,scale=2) private BigDecimal price;
 @Column(nullable=false,length=30) private String status="AVAILABLE";
 @Column(nullable=false,updatable=false) private Instant createdAt;
 @Column(nullable=false) private Instant updatedAt;
 protected Book() {}
 public Book(String title,String author,String isbn,BigDecimal price) { this.title=title; this.author=author; this.isbn=isbn; this.price=price; }
 @PrePersist void onCreate(){ Instant n=Instant.now(); createdAt=n; updatedAt=n; }
 @PreUpdate void onUpdate(){ updatedAt=Instant.now(); }
 public Long getId(){return id;} public String getTitle(){return title;} public String getAuthor(){return author;} public String getIsbn(){return isbn;} public BigDecimal getPrice(){return price;} public String getStatus(){return status;} public Instant getCreatedAt(){return createdAt;} public Instant getUpdatedAt(){return updatedAt;}
 public void update(String title,String author,String isbn,BigDecimal price,String status){this.title=title;this.author=author;this.isbn=isbn;this.price=price;this.status=status;}
}
