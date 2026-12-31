package com.back.boundedContext.search.in;

import com.back.boundedContext.search.app.facade.SearchFacade;
import com.back.boundedContext.search.domain.SearchPost;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/search")
public class SearchController {

    private final SearchFacade searchFacade;

    @GetMapping("/posts")
    public Page<SearchPost> search(
            @RequestParam String keyword,
            @RequestParam(required = false) String authorName,
            Pageable pageable
    ) {
        return searchFacade.search(
                keyword, authorName, pageable
        );
    }
}