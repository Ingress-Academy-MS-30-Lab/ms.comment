package az.ingress.model.request;

import az.ingress.annotation.LogIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CommentRequest {
    @NotNull
    private Long productId;
    @NotBlank
    @LogIgnore
    private String content;
}
