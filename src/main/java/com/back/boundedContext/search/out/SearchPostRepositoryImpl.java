package com.back.boundedContext.search.out;

import com.back.boundedContext.search.domain.SearchPost;
import com.back.boundedContext.search.domain.SearchPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SearchPostRepositoryImpl
        implements SearchPostRepository {

    private final ElasticsearchPostRepository repository;

    @Override
    public void save(SearchPost post) {

        repository.save(SearchPostDocument.from(post));
    }

    @Override
    public Page<SearchPost> findByTitle(
            String keyword, Pageable pageable
    ) {
        return repository.findByTitle(keyword, pageable)
                .map(SearchPostDocument::toDomain);
    }

    @Override
    public Page<SearchPost> findByTitleAndAuthorName(
            String keyword, String authorName, Pageable pageable
    ) {
        return repository.findByTitleAndAuthorName(
                keyword, authorName, pageable
        ).map(SearchPostDocument::toDomain);
    }
}