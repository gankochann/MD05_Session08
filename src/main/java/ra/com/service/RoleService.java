package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.com.model.Role;
import ra.com.repository.IRole;
import ra.com.repository.IUser;

@Service
public class RoleService {
    @Autowired
    private IRole role;

    public Role findByRoleName(String roleName){
        return role.findRoleByRoleName(roleName);
    }

}
