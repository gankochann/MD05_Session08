package ra.com.dto;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ra.com.model.Role;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserDto {
    private String username;
    private String password;
}
