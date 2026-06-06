package co.istad.hom.webmvc.elearning.category.dto;

public record CategoryResponse(
        Integer id,
        String name,
        Boolean isDeleted
) {
}