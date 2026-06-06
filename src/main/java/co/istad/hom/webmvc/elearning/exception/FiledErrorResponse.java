package co.istad.hom.webmvc.elearning.exception;

public record FiledErrorResponse(
        String filed,
        String reason
) {
}