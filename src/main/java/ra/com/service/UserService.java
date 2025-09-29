package ra.com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import ra.com.dto.UserDto;
import ra.com.dto.UserLogin;
import ra.com.model.Role;
import ra.com.model.User;
import ra.com.repository.IUser;
import ra.com.security.jwt.JwtProvider;

@Service
@Lazy
public class UserService {
    @Autowired
    private IUser iUser;
    @Autowired
    private RoleService roleService;
    @Autowired
    private JwtProvider jwtProvider;

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public User findByUsername(String username){
        return iUser.findByUsername(username);
    }

    public User register(UserDto userDto){
        User isExist = iUser.findByUsername(userDto.getUsername());
        if(isExist != null){
            return null;
        }else {
            Role role = roleService.findByRoleName("USER");
            User user = User
                    .builder()
                    .username(userDto.getUsername())
                    .password(passwordEncoder.encode(userDto.getPassword()))
                    .role(role)
                    .build();
            try {
                return iUser.save(user);
            } catch (Exception e) {

                e.printStackTrace();
                return  null;
            }
        }
    }

    public UserLogin login(UserDto userDto){
        User user = findByUsername(userDto.getUsername());
        if(user != null && passwordEncoder.matches(userDto.getPassword(), user.getPassword())){
            return UserLogin
                    .builder()
                    .username(userDto.getUsername())
                    .token(jwtProvider.getSecret(userDto.getUsername()))
                    .build();
        }else {
            return null;
        }
    }


}
