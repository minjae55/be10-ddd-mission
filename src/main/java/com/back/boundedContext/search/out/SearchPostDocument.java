package com.back.boundedContext.search.out;

import com.back.boundedContext.search.domain.SearchPost;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.*;

@Getter
@AllArgsConstructor
@Document(indexName = "posts")
@Setting(settingPath = "elasticsearch/posts-settings.json")
public class SearchPostDocument {

    @Id
    private String id;

    @Field(type = FieldType.Text, analyzer = "nori")
    private String title;

    @Field(type = FieldType.Keyword)
    private String authorName;

    public static SearchPostDocument from(SearchPost post) {
        return new SearchPostDocument(
                post.id(),
                post.title(),
                post.authorName()
        );
    }

    public SearchPost toDomain() {
        return new SearchPost(id, title, authorName);
    }
}