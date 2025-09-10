package in.paytrack.billingsoftware.service.impl;

import in.paytrack.billingsoftware.io.CategoryRequest;
import in.paytrack.billingsoftware.io.CategoryResponse;
import in.paytrack.billingsoftware.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    @Override
    public CategoryResponse addCategory(CategoryRequest request) {
        return null;
    }
}
