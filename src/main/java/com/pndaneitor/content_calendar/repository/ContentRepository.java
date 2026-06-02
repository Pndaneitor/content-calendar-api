package com.pndaneitor.content_calendar.repository;

import com.pndaneitor.content_calendar.model.Content;
import com.pndaneitor.content_calendar.model.Status;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.ListCrudRepository;

import java.util.List;

public interface ContentRepository extends ListCrudRepository<Content, Integer> {

    List<Content> findAllByTitleContains(String keyword);


    @Query("""

    SELECT * FROM Content
    WHERE status = : status

""")
    List<Content> listByStatus(Status status);

}
