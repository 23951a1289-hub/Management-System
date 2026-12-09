package com.example.library.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*;
@Entity @Table(name="books")
public class Book {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String title; @NotBlank private String author;
 @NotBlank @Column(unique=true) private String isbn; @NotBlank private String category;
 @Min(0) private int totalCopies; @Min(0) private int availableCopies;
 public Long getId(){return id;} public void setId(Long v){id=v;}
 public String getTitle(){return title;} public void setTitle(String v){title=v;}
 public String getAuthor(){return author;} public void setAuthor(String v){author=v;}
 public String getIsbn(){return isbn;} public void setIsbn(String v){isbn=v;}
 public String getCategory(){return category;} public void setCategory(String v){category=v;}
 public int getTotalCopies(){return totalCopies;} public void setTotalCopies(int v){totalCopies=v;}
 public int getAvailableCopies(){return availableCopies;} public void setAvailableCopies(int v){availableCopies=v;}
}