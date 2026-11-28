package com.example.appdev_debugging.data;

import com.example.appdev_debugging.data.model.User;

public abstract class UserRepository {
    /** @return the user with this email, or null if none exists. Email lookup is case-insensitive. */
    public abstract User findByEmail(String email);

    /** @return true if a user with this email already exists. */
    public abstract boolean exists(String email);

    /**
     * Adds a new user.
     * @return true if saved, false if a user with the same email already exists.
     */
    public abstract boolean add(User user);
}
