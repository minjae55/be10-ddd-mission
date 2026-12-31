package com.back.boundedContext.search.in;

import com.back.boundedContext.search.app.facade.SearchFacade;
import com.back.boundedContext.search.domain.SearchPost;
import com.back.shared.post.event.PostCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class SearchEventListener {

    private final SearchFacade searchFacade;

    @TransactionalEventListener
    public void handle(PostCreatedEvent event) {

        var payload = event.getPostCreatedPayload();

        SearchPost searchPost = new SearchPost(
                String.valueOf(payload.id()),
                payload.title(),
                payload.authorName()
        );

        searchFacade.save(searchPost);
    }
}