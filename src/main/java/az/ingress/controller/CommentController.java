package az.ingress.controller;

import az.ingress.model.criteria.PageCriteria;
import az.ingress.model.request.CommentRequest;
import az.ingress.model.response.CommentResponse;
import az.ingress.model.response.PageableResponse;
import az.ingress.service.abstraction.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import static az.ingress.model.constants.HeaderConstants.USER_ID;
import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequestMapping("/v1/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createComment(@RequestHeader(USER_ID) Long userId,
                              @RequestBody CommentRequest commentRequest) {
        commentService.createComment(userId, commentRequest);
    }

    @PutMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void updateComment(@PathVariable Long id,
                              @RequestHeader(USER_ID) Long userId,
                              @RequestBody CommentRequest commentRequest) {
        commentService.updateComment(id, userId, commentRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteComment(@PathVariable Long id,
                              @RequestHeader(USER_ID) Long userId) {
        commentService.deleteComment(id, userId);
    }

    @GetMapping("/{productId}")
    public PageableResponse<CommentResponse> getComments(@PathVariable Long productId,
                                                         PageCriteria pageCriteria) {
        return commentService.getComments(productId, pageCriteria);
    }

    @GetMapping("/{productId}/comments-count")
    public long getCommentCount(@PathVariable Long productId) {
        return commentService.getCommentCount(productId);
    }
}
