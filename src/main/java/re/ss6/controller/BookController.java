package re.ss6.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import re.ss6.model.Book;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {

    private List<Book> getSampleBooks() {
        return List.of(
                new Book(1, "Lập trình Java cơ bản", "Nguyễn Văn A", 250000),
                new Book(2, "Lập trình Java Web Application", "Trần Văn B", 320000),
                new Book(3, "Lập trình Fundamental", "Lê Văn C", 410000),
                new Book(4, "Cấu trúc dữ liệu và giải thuật ", "Phạm Văn D", 290000)
        );
    }

    @GetMapping
    public String showBookList(Model model) {
        model.addAttribute("books", getSampleBooks());
        model.addAttribute("pageTitle", "Danh sách sách");
        return "books/list";
    }

    @GetMapping("/{id}")
    public String showBookDetail(@PathVariable("id") int id, Model model) {
        Book foundBook = getSampleBooks()
                .stream()
                .filter(book -> book.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", foundBook);
        model.addAttribute("pageTitle", "Chi tiết sách");
        return "books/detail";
    }
}