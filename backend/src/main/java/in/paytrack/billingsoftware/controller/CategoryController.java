package in.paytrack.billingsoftware.controller;

import in.paytrack.billingsoftware.io.CategoryRequest;
import in.paytrack.billingsoftware.io.CategoryResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @PostMapping
    public CategoryResponse addCategory(@RequestBody CategoryRequest request) {
        System.out.println("addCategory");
        return null;
    }
}
