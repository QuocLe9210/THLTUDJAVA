package nhom10.laquoc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import nhom10.laquoc.entities.Role;

@Repository
public interface IRoleRepository extends JpaRepository<Role, Long> {

    Role findByName(String name);
}
