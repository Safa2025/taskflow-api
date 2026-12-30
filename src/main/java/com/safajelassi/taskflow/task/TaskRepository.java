package com.safajelassi.taskflow.task;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TaskRepository extends JpaRepository<Task, Long> {

    Page<Task> findByStatus(TaskStatus status, Pageable pageable);

    @Query("select t from Task t where lower(t.title) like lower(concat('%', :q, '%'))")
    Page<Task> search(@Param("q") String query, Pageable pageable);

    long countByStatus(TaskStatus status);
}
