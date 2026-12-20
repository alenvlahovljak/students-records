package ba.unze.demo.model;

import java.util.Objects;
import java.util.Optional;

/** One application-owned session for the currently signed-in user. */
public final class UserSession {
    private User currentUser;

    public Optional<User> currentUser() {
        return Optional.ofNullable(currentUser);
    }

    public void signIn(User user) {
        currentUser = Objects.requireNonNull(user);
    }

    public void clear() {
        currentUser = null;
    }
}
