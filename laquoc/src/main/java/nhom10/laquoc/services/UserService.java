package nhom10.laquoc.services;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import nhom10.laquoc.entities.Role; // Import Role
import nhom10.laquoc.entities.User;
import nhom10.laquoc.repositories.IRoleRepository; // Import Repo
import nhom10.laquoc.repositories.IUserRepository;

@Service
@Transactional
public class UserService implements UserDetailsService {

    @Autowired
    private IUserRepository userRepository;
    @Autowired
    private IRoleRepository roleRepository; // Inject Role Repo

    // Lưu người dùng mới
    public void save(User user) {
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));

        // --- GÁN QUYỀN MẶC ĐỊNH: USER ---
        Role userRole = roleRepository.findByName("USER");
        if (userRole == null) {
            // Nếu chưa có role USER trong DB thì tạo mới (đề phòng DB rỗng)
            userRole = new Role();
            userRole.setName("USER");
            userRole.setDescription("Người dùng thường");
            roleRepository.save(userRole);
        }
        user.getRoles().add(userRole);
        // -------------------------------

        userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
