package queueup.api.dtos.responses;

public record CategoryResponseDto(
    Long id,
    String name,
    String defaultPriority,
    int averageServiceTimeMinutes,
    String prefix,
    Long businessId

) {

}
