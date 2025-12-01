package az.ingress.dao.repository;

import az.ingress.dao.entity.CommentEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface CommentRepository extends PagingAndSortingRepository<CommentEntity, Long> {

    Page<CommentEntity> findByProductId(Long productId, Pageable pageable);

    long countByProductId(Long productId);
}
