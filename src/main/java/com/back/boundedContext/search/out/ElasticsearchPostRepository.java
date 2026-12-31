package com.back.boundedContext.search.out;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.elasticsearch.annotations.Query;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface ElasticsearchPostRepository
        extends ElasticsearchRepository<SearchPostDocument, String> {

    @Query("""
            {
                "match": {
                    "title": "?0"
                }
            }
            """)
    Page<SearchPostDocument> findByTitle(
            String keyword, Pageable pageable
    );

    @Query("""
            {
                "bool": {
                    "must": [
                        { "match": { "title": "?0" } }
                    ],
                    "filter": [
                        { "term": { "authorName": "?1" } }
                    ]
                }
            }
            """)
    Page<SearchPostDocument> findByTitleAndAuthorName(
            String keyword, String authorName, Pageable pageable
    );
}