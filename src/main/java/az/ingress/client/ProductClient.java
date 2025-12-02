package az.ingress.client;


import az.ingress.client.decoder.CustomErrorDecoder;
import lombok.Getter;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "ms.comment",
        path = "internal",
        url = "${client.urls.ms-product",
        configuration = CustomErrorDecoder.class
)
public interface ProductClient {

    @GetMapping("/v1/products/{id}/validate")
    boolean validateProduct(@PathVariable Long id);
}
