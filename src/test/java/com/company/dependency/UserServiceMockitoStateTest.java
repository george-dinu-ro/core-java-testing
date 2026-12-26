package com.company.dependency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceMockitoStateTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private UserService userService;

    @Test
    void whenUserAlreadyExistsThenThrowIllegalArgumentException() {
        var user = new User(1, "John", "john@email.com");

        when(userRepository
                .findByEmail(any(User.class)))
                .thenReturn(true);

        var exception = assertThrows(
                IllegalArgumentException.class,
                () -> userService.save(user));

        assertEquals("User with email already exists", exception.getMessage());

        verify(userRepository)
                .findByEmail(any(User.class));

        verify(emailService, never())
                .sendEmail(user);
    }

    @Test
    void whenCantSendEmailThenThrowIllegalStateException() {
        var user = new User(1, "John", "john@email.com");

        when(userRepository
                .findByEmail(any(User.class)))
                .thenReturn(false);

        when(userRepository
                .save(any(User.class)))
                .thenAnswer(returnsFirstArg());

        when(emailService
                .sendEmail(any(User.class)))
                .thenReturn(false);

        var exception = assertThrows(
                IllegalStateException.class,
                () -> userService.save(user));

        assertEquals("Unable to send email", exception.getMessage());

        verify(userRepository)
                .findByEmail(any(User.class));

        verify(userRepository)
                .save(any(User.class));

        verify(emailService)
                .sendEmail(user);
    }

    @Test
    void whenAddNewUserSuccessfullyThenDoNothing() {
        var user = new User(1, "John", "john@email.com");

        when(userRepository
                .findByEmail(any(User.class)))
                .thenReturn(false);

        when(userRepository
                .save(any(User.class)))
                .thenAnswer(returnsFirstArg());

        when(emailService
                .sendEmail(any(User.class)))
                .thenReturn(true);

        userService.save(user);

        verify(userRepository)
                .findByEmail(any(User.class));

        verify(userRepository)
                .save(any(User.class));

        verify(emailService)
                .sendEmail(user);
    }

}