package az.ingress.mapper;

import az.ingress.dao.entity.CommentEntity;
import az.ingress.model.request.CommentRequest;
import az.ingress.model.response.CommentResponse;

import static az.ingress.model.enums.CommentStatus.ACTIVE;
import static az.ingress.model.enums.CommentStatus.DELETED;

public enum CommentMapper {

    COMMENT_MAPPER;

    public CommentEntity toEntity(Long userId, CommentRequest commentRequest) {
        return CommentEntity.builder()
                .userId(userId)
                .productId(commentRequest.getProductId())
                .content(commentRequest.getContent())
                .status(ACTIVE)
                .build();
    }

    public void updateEntity(CommentEntity commentEntity, CommentRequest commentRequest) {
        commentEntity.setContent(commentRequest.getContent());
    }

    public void updateStatus(CommentEntity commentEntity) {
        commentEntity.setStatus(DELETED);
    }

    public CommentResponse toResponse(CommentEntity commentEntity) {
        return CommentResponse.builder()
                .id(commentEntity.getId())
                .userId(commentEntity.getUserId())
                .productId(commentEntity.getProductId())
                .content(commentEntity.getContent())
                .updatedAt(commentEntity.getUpdatedAt())
                .createdAt(commentEntity.getCreatedAt())
                .build();
    }
}
