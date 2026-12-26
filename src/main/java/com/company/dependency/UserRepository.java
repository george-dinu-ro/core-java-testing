package com.company.dependency;

public interface UserRepository {

    boolean findByEmail(User user);

    User save(User user);

}
