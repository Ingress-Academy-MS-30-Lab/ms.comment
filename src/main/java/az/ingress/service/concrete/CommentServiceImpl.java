package az.ingress.service.concrete;

import az.ingress.annotation.Log;
import az.ingress.client.ProductClient;
import az.ingress.dao.entity.CommentEntity;
import az.ingress.dao.repository.CommentRepository;
import az.ingress.exception.NotFoundException;
import az.ingress.model.criteria.PageCriteria;
import az.ingress.model.request.CommentRequest;
import az.ingress.model.response.CommentResponse;
import az.ingress.model.response.PageableResponse;
import az.ingress.service.abstraction.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Objects;

import static az.ingress.exception.ErrorMessage.COMMENT_NOT_FOUND;
import static az.ingress.mapper.CommentMapper.COMMENT_MAPPER;
import static az.ingress.mapper.PageableMapper.PAGEABLE_MAPPER;

@Service
@RequiredArgsConstructor
@Log
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final ProductClient productClient;

    @Override
    public void createComment(Long userId, CommentRequest commentRequest) {
        var checkProductIfExist = productClient.validateProduct(commentRequest.getProductId());
        if (checkProductIfExist) {
            commentRepository.save(COMMENT_MAPPER.toEntity(userId, commentRequest));
        }
    }

    @Override
    public void updateComment(Long id, Long userId, CommentRequest commentRequest) {
        var comment = fetchCommentIfExist(id, userId);
        COMMENT_MAPPER.updateEntity(comment, commentRequest);
        commentRepository.save(comment);
    }

    @Override
    public void deleteComment(Long id, Long userId) {
        var comment = fetchCommentIfExist(id, userId);
        COMMENT_MAPPER.updateStatus(comment);
        commentRepository.save(comment);
    }

    @Override
    public PageableResponse<CommentResponse> getComments(Long productId, PageCriteria pageCriteria) {
        var comments = commentRepository.findByProductId(productId, PAGEABLE_MAPPER.toPageable(pageCriteria));
        return PAGEABLE_MAPPER.toPageableResponse(comments, COMMENT_MAPPER::toResponse);
    }

    private CommentEntity fetchCommentIfExist(Long id, Long userId) {
        return commentRepository.findByIdAndUserId(id, userId).
                orElseThrow(() -> new NotFoundException(COMMENT_NOT_FOUND.getValue()));
    }
}
