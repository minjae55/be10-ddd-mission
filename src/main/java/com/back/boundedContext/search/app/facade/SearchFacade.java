package com.back.boundedContext.search.app.facade;

import com.back.boundedContext.search.app.useCase.SaveSearchPostUseCase;
import com.back.boundedContext.search.app.useCase.SearchPostUseCase;
import com.back.boundedContext.search.domain.SearchPost;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SearchFacade {

    private final SaveSearchPostUseCase saveSearchPostUseCase;
    private final SearchPostUseCase searchPostUseCase;

    public void save(SearchPost post) {
        saveSearchPostUseCase.execute(post);
    }

    public Page<SearchPost> search(
            String keyword, String authorName, Pageable pageable
    ) {
        return searchPostUseCase.execute(
                keyword, authorName, pageable
        );
    }
}