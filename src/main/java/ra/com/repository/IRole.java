package ra.com.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.Role;

public interface IRole extends JpaRepository<Role, Long> {
    Role findRoleByRoleName(String roleName);
}
