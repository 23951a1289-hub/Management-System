package com.example.library.controller;
import com.example.library.model.*; import com.example.library.repository.*;
import jakarta.validation.Valid; import org.springframework.stereotype.Controller; import org.springframework.ui.Model;
import org.springframework.validation.BindingResult; import org.springframework.web.bind.annotation.*; import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;
@Controller
public class LibraryController {
 private final BookRepository books; private final MemberRepository members; private final LoanRepository loans;
 public LibraryController(BookRepository b,MemberRepository m,LoanRepository l){books=b;members=m;loans=l;}
 @GetMapping("/") public String home(Model x){x.addAttribute("bookCount",books.count());x.addAttribute("memberCount",members.count());x.addAttribute("activeLoans",loans.countByStatus("ISSUED"));return "dashboard";}
 @GetMapping("/books") public String books(@RequestParam(required=false) String q,Model x){x.addAttribute("books",q==null||q.isBlank()?books.findAll():books.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCaseOrIsbnContainingIgnoreCase(q,q,q));x.addAttribute("q",q==null?"":q);return "books";}
 @GetMapping("/books/new") public String newBook(Model x){x.addAttribute("book",new Book());return "book-form";}
 @PostMapping("/books/save") public String save(@Valid @ModelAttribute Book book,BindingResult r,RedirectAttributes ra){if(r.hasErrors())return "book-form";if(book.getId()==null&&book.getAvailableCopies()==0)book.setAvailableCopies(book.getTotalCopies());if(book.getAvailableCopies()>book.getTotalCopies()){ra.addFlashAttribute("error","Available copies cannot exceed total copies.");return "redirect:/books";}books.save(book);ra.addFlashAttribute("message","Book saved.");return "redirect:/books";}
 @GetMapping("/books/{id}/edit") public String edit(@PathVariable Long id,Model x){x.addAttribute("book",books.findById(id).orElseThrow());return "book-form";}
 @PostMapping("/books/{id}/delete") public String delete(@PathVariable Long id,RedirectAttributes ra){if(loans.findAll().stream().anyMatch(l->l.getBook().getId().equals(id)&&"ISSUED".equals(l.getStatus())))ra.addFlashAttribute("error","Book has an active loan.");else books.deleteById(id);return "redirect:/books";}
 @GetMapping("/members") public String members(Model x){x.addAttribute("members",members.findAll());return "members";}
 @GetMapping("/members/new") public String newMember(Model x){x.addAttribute("member",new Member());return "member-form";}
 @PostMapping("/members/save") public String saveMember(@Valid @ModelAttribute Member m,BindingResult r){if(r.hasErrors())return "member-form";members.save(m);return "redirect:/members";}
 @GetMapping("/loans") public String loans(Model x){x.addAttribute("loans",loans.findAll());x.addAttribute("books",books.findAll());x.addAttribute("members",members.findAll());return "loans";}
 @PostMapping("/loans/issue") public String issue(@RequestParam Long bookId,@RequestParam Long memberId,RedirectAttributes ra){Book b=books.findById(bookId).orElseThrow();Member m=members.findById(memberId).orElseThrow();if(b.getAvailableCopies()<1){ra.addFlashAttribute("error","No copies available.");return "redirect:/loans";}b.setAvailableCopies(b.getAvailableCopies()-1);books.save(b);Loan l=new Loan();l.setBook(b);l.setMember(m);l.setIssueDate(LocalDate.now());l.setDueDate(LocalDate.now().plusDays(14));l.setStatus("ISSUED");loans.save(l);return "redirect:/loans";}
 @PostMapping("/loans/{id}/return") public String giveBack(@PathVariable Long id){Loan l=loans.findById(id).orElseThrow();if("ISSUED".equals(l.getStatus())){l.setStatus("RETURNED");l.setReturnDate(LocalDate.now());Book b=l.getBook();b.setAvailableCopies(b.getAvailableCopies()+1);books.save(b);loans.save(l);}return "redirect:/loans";}
}