package in.sunilhirole.expenseTracker.repository;

import in.sunilhirole.expenseTracker.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {
}
