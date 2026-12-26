package com.company.dependency;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.AdditionalAnswers.returnsFirstArg;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceMockitoBehaviorTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    @InjectMocks
    private UserService userService;

    @Test
    void whenCallFindByEmailThenUseValidEmail() {
        var user = new User(1, "John", "john@email.com");
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        when(userRepository.findByEmail(any(User.class)))
                .thenReturn(false);

        when(userRepository.save(any(User.class)))
                .thenAnswer(returnsFirstArg());

        when(emailService.sendEmail(any(User.class)))
                .thenReturn(true);

        userService.save(user);

        verify(userRepository)
                .findByEmail(captor.capture());

        verify(userRepository)
                .save(any(User.class));

        verify(emailService)
                .sendEmail(any(User.class));

        assertSame(user, captor.getValue());
    }

    @Test
    void whenCallSaveThenUseValidEmail() {
        var user = new User(1, "John", "john@email.com");
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        when(userRepository.findByEmail(any(User.class)))
                .thenReturn(false);

        when(userRepository.save(any(User.class)))
                .thenAnswer(returnsFirstArg());

        when(emailService.sendEmail(any(User.class)))
                .thenReturn(true);

        userService.save(user);

        verify(userRepository)
                .findByEmail(any(User.class));

        verify(userRepository)
                .save(captor.capture());

        verify(emailService)
                .sendEmail(any(User.class));

        assertSame(user, captor.getValue());
    }

    @Test
    void whenCallSaveEmailThenUseValidEmail() {
        var user = new User(1, "John", "john@email.com");
        ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

        when(userRepository.findByEmail(any(User.class)))
                .thenReturn(false);

        when(userRepository.save(any(User.class)))
                .thenAnswer(returnsFirstArg());

        when(emailService.sendEmail(any(User.class)))
                .thenReturn(true);

        userService.save(user);

        verify(userRepository)
                .findByEmail(any(User.class));

        verify(userRepository)
                .save(any(User.class));

        verify(emailService)
                .sendEmail(captor.capture());

        assertSame(user, captor.getValue());
    }

}
