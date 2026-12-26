package com.company.dependency;

public class UserService {

    private final UserRepository userRepository;

    private final EmailService emailService;

    public UserService(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public void save(User user) {
        if (userRepository.findByEmail(user)) {
            throw new IllegalArgumentException("User with email already exists");
        }

        user = userRepository.save(user);

        if (!emailService.sendEmail(user)) {
            throw new IllegalStateException("Unable to send email");
        }
    }

}
