package com.back.boundedContext.search.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface SearchPostRepository {

    void save(SearchPost post);

    Page<SearchPost> findByTitle(
            String keyword, Pageable pageable
    );

    Page<SearchPost> findByTitleAndAuthorName(
            String keyword, String authorName, Pageable pageable
    );
}