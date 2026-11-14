package queueup.api.mappers;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;

import lombok.AllArgsConstructor;

import queueup.api.dtos.requests.CategoryRequestDto;

import queueup.api.dtos.responses.CategoryResponseDto;
import queueup.api.entities.Business;
import queueup.api.entities.Category;

import queueup.api.entities.enums.Priority;
import queueup.api.shared.util.EnumUtils;

@Component
@AllArgsConstructor
public class CategoryMapper {

    public CategoryResponseDto toResponseDto(Category entity) {
        return new CategoryResponseDto(
                entity.getId(),
                entity.getName(),
                entity.getDefaultPriority().toString(),
                entity.getAverageServiceTimeMinutes(),
                entity.getPrefix(),
                entity.getBusiness().getId()

        );
    }

    public Category toEntity(CategoryRequestDto requestDto, Business business) {
        return Category.builder()
                .name(requestDto.name())
                .defaultPriority(EnumUtils.parse(Priority.class, requestDto.defaultPriority(), "defaultPriority"))
                .averageServiceTimeMinutes(requestDto.averageServiceTimeMinutes())
                .business(business)
                .prefix(requestDto.prefix())
                .build();

    }

    public void updateEntityFromRequestDto(CategoryRequestDto requestDto, Category existingEntity, Business business) {
        existingEntity.setName(requestDto.name());
        existingEntity
                .setDefaultPriority(EnumUtils.parse(Priority.class, requestDto.defaultPriority(), "defaultPriority"));
        existingEntity.setAverageServiceTimeMinutes(requestDto.averageServiceTimeMinutes());
        existingEntity.setBusiness(business);
        existingEntity.setPrefix(requestDto.prefix());
    }

    public Page<CategoryResponseDto> toResponseDtoPage(Page<Category> entityCategory) {
        return entityCategory.map(this::toResponseDto);
    }
}
