package sprinboot.blogsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotNull(message = "User ID is required")
    private Integer userId;

    @NotNull(message = "Post ID is required")
    private Integer postId;

    @NotEmpty(message = "Content cannot be empty")
    @Column(columnDefinition = "text not null")
    private String content;


    @Column(columnDefinition = "date not null")
    private LocalDate commentDate;
}
