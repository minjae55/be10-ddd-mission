package com.back.boundedContext.search.app.useCase;

import com.back.boundedContext.search.domain.SearchPost;
import com.back.boundedContext.search.domain.SearchPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SearchPostUseCase {

    private final SearchPostRepository repository;

    public Page<SearchPost> execute(
            String keyword, String authorName, Pageable pageable
    ) {

        if (authorName == null || authorName.isBlank()) {
            return repository.findByTitle(keyword, pageable);
        }

        return repository.findByTitleAndAuthorName(
                keyword, authorName, pageable
        );
    }
}