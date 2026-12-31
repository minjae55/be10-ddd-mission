package com.back.boundedContext.search.app.useCase;

import com.back.boundedContext.search.domain.SearchPost;
import com.back.boundedContext.search.domain.SearchPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SaveSearchPostUseCase {

    private final SearchPostRepository repository;

    public void execute(SearchPost post) {
        repository.save(post);
    }
}