package in.sunilhirole.expenseTracker.controllers;

import in.sunilhirole.expenseTracker.dto.requests.SignUpRequest;
import in.sunilhirole.expenseTracker.models.User;
import in.sunilhirole.expenseTracker.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
        public User signUp(@Valid @RequestBody SignUpRequest request) {
        return userService.signUp(request);
    }
}
