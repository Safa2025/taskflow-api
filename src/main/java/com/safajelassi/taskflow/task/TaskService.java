package com.safajelassi.taskflow.task;

import com.safajelassi.taskflow.task.dto.TaskRequest;
import com.safajelassi.taskflow.task.dto.TaskResponse;
import com.safajelassi.taskflow.task.dto.TaskStats;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class TaskService {

    private final TaskRepository repository;

    public TaskService(TaskRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public Page<TaskResponse> list(TaskStatus status, String query, Pageable pageable) {
        Page<Task> page;
        if (query != null && !query.isBlank()) page = repository.search(query.trim(), pageable);
        else if (status != null) page = repository.findByStatus(status, pageable);
        else page = repository.findAll(pageable);
        return page.map(TaskResponse::from);
    }

    @Transactional(readOnly = true)
    public TaskResponse get(Long id) { return TaskResponse.from(find(id)); }

    public TaskResponse create(TaskRequest request) {
        Task task = new Task();
        apply(task, request);
        return TaskResponse.from(repository.save(task));
    }

    public TaskResponse update(Long id, TaskRequest request) {
        Task task = find(id);
        apply(task, request);
        return TaskResponse.from(repository.save(task));
    }

    public void delete(Long id) { repository.delete(find(id)); }

    @Transactional(readOnly = true)
    public TaskStats stats() {
        return new TaskStats(repository.count(), repository.countByStatus(TaskStatus.TODO),
                repository.countByStatus(TaskStatus.IN_PROGRESS), repository.countByStatus(TaskStatus.DONE));
    }

    private Task find(Long id) { return repository.findById(id).orElseThrow(() -> new TaskNotFoundException(id)); }

    private void apply(Task task, TaskRequest r) {
        task.setTitle(r.title().trim());
        task.setDescription(r.description());
        if (r.status() != null) task.setStatus(r.status());
        if (r.priority() != null) task.setPriority(r.priority());
        task.setDueDate(r.dueDate());
    }
}
