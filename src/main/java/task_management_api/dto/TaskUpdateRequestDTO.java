package task_management_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TaskUpdateRequestDTO {

    @NotBlank(message = "Task title cannot be blank")
    private String title;

    private String description;
    private boolean completed;
}
