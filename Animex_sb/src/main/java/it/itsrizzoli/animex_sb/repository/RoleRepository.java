package it.itsrizzoli.animex_sb.repository;

import it.itsrizzoli.animex_sb.entity.Role;
import it.itsrizzoli.animex_sb.entity.RoleType;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(final RoleType name);
}
