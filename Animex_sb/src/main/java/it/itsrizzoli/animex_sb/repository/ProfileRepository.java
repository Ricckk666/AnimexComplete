package it.itsrizzoli.animex_sb.repository;

import it.itsrizzoli.animex_sb.entity.Account;
import it.itsrizzoli.animex_sb.entity.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long>, JpaSpecificationExecutor<Profile> {


   Optional <Profile> findProfileByAccount(final Account account);

   boolean existsProfileByName(final String name);
}
