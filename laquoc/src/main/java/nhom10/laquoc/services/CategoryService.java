package nhom10.laquoc.services;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import nhom10.laquoc.entities.Category;
import nhom10.laquoc.repositories.ICategoryRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class CategoryService {

    private final ICategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }
}
