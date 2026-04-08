package com.example.demo;

    import org.springframework.stereotype.Component;

    @Component
    public class TaskMapper {

        public TaskDto toDto(Task task) {
            if (task == null) {
                return null;
            }

            TaskDto dto = new TaskDto();
            dto.setId(task.getId());
            dto.setName(task.getName());
            dto.setDescription(task.getDescription());
            dto.setStatus(task.getStatus());

            return dto;
        }

        public Task toEntity(TaskDto dto) {
            if (dto == null) {
                return null;
            }

            Task task = new Task();
            task.setId(dto.getId());
            task.setName(dto.getName());
            task.setDescription(dto.getDescription());
            task.setStatus(dto.getStatus());

            return task;
        }
    }

