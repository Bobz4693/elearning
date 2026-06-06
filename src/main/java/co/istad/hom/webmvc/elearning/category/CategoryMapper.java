package co.istad.hom.webmvc.elearning.category;

import co.istad.hom.webmvc.elearning.category.dto.CategoryRequest;
import co.istad.hom.webmvc.elearning.category.dto.CategoryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    Category categoryRequestToCategory(CategoryRequest categoryRequest);

    CategoryResponse categoryToCategoryResponse(Category category);

}