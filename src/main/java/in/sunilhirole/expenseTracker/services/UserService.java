package in.sunilhirole.expenseTracker.services;

import in.sunilhirole.expenseTracker.dto.requests.SignUpRequest;
import in.sunilhirole.expenseTracker.models.User;
import in.sunilhirole.expenseTracker.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User signUp(SignUpRequest request) {
        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode((request.getPassword())))
                .build();
        return userRepository.save(user);
    }

}
