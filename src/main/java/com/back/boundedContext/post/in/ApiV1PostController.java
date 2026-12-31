package com.back.boundedContext.post.in;

import com.back.boundedContext.post.app.facade.PostFacade;
import com.back.shared.post.dto.post.PostInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/post/posts")
public class ApiV1PostController {

    private final PostFacade postFacade;

    @PostMapping
    public PostInfo write(
            @RequestParam String username,
            @RequestParam String title,
            @RequestParam String content
    ) {
        var author = postFacade.findMemberByUsername(username)
                .orElseThrow();

        var result = postFacade.write(author, title, content);

        return PostInfo.fromPost(result.getData());
    }

    @GetMapping
    public List<PostInfo> getItems() {

        return postFacade.getItems();
    }

    @GetMapping("/{id}")
    public PostInfo getItem(@PathVariable int id) {
        return postFacade.getItem(id);
    }

}
