package co.istad.hom.webmvc.elearning.student.dto;


import co.istad.hom.webmvc.elearning.feature.auth.dto.GenderOptions;

public record UpdateStudentProfileRequest(
        String firstName,
        String lastName,
        GenderOptions gender,
        String biography,
        String profilePicture,
        String university,
        String major,
        String phoneNumber,
        String githubLink,
        String facebookLink
) {
}