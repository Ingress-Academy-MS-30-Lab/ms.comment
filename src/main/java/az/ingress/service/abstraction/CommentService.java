package az.ingress.service.abstraction;

import az.ingress.model.criteria.PageCriteria;
import az.ingress.model.request.CommentRequest;
import az.ingress.model.response.CommentResponse;
import az.ingress.model.response.PageableResponse;

public interface CommentService {

    void createComment(Long userId, CommentRequest commentRequest);

    void updateComment(Long id, Long userId, CommentRequest commentRequest);

    void deleteComment(Long id, Long userId);

    PageableResponse<CommentResponse> getComments(Long productId, PageCriteria pageCriteria);

    long getCommentCount(Long productId);
}
