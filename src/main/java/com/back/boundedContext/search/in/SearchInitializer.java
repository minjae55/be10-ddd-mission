package com.back.boundedContext.search.in;

import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.boundedContext.search.app.facade.SearchFacade;
import com.back.boundedContext.search.domain.SearchPost;
import com.back.shared.post.dto.post.PostCreatedPayload;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class SearchInitializer {

    private final PostFacade postFacade;
    private final SearchFacade searchFacade;

    @EventListener(ApplicationReadyEvent.class)
    public void syncAll() {

        List<PostCreatedPayload> posts = postFacade.getSearchItems();

        for (PostCreatedPayload post : posts) {

            SearchPost searchPost = new SearchPost(
                    String.valueOf(post.id()),
                    post.title(),
                    post.authorName()
            );

            searchFacade.save(searchPost);
        }

        log.info("게시글 검색 데이터 동기화 완료: {}건", posts.size());
    }
}