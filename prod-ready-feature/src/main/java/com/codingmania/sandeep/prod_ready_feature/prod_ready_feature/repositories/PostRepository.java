package com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.repositories;

import com.codingmania.sandeep.prod_ready_feature.prod_ready_feature.entities.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<PostEntity, Long> {
}
