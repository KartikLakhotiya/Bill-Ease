package in.paytrack.billingsoftware.service;

import in.paytrack.billingsoftware.io.CategoryRequest;
import in.paytrack.billingsoftware.io.CategoryResponse;

public interface CategoryService {

    CategoryResponse addCategory(CategoryRequest request);
}
