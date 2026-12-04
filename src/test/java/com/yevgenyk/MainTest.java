package com.yevgenyk;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.oneOf;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.junit.jupiter.api.Test;

/**
 * Main class tests template.
 *
 * @author Yevgeny Kuznetsov
 * @since 1.0.0, 19 August 2019
 **/
public class MainTest {

    @Test
    public void shouldRunMain() {
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void shouldLoadPropertyFilteredByActiveProfile() {
        final Properties properties = Main.loadPropertiesFromFile(Main.PROPERTIES_FILE);

        // the build replaces the @p1@ token with the value from profile-<profile>.gradle
        assertThat("p1 should come from the active profile", properties.getProperty("p1"),
                is(oneOf("development_profile_is_active", "production_profile_is_active")));
    }

    @Test
    public void shouldReturnEmptyPropertiesForMissingFile() {
        assertThat("Missing file should give empty properties",
                Main.loadPropertiesFromFile("does-not-exist.properties").isEmpty(), is(true));
    }

    @Test
    public void shouldReturnEmptyPropertiesWhenReadFails() {
        final InputStream failingStream = new InputStream() {
            @Override
            public int read() throws IOException {
                throw new IOException("Simulated read failure");
            }
        };

        assertThat("Unreadable stream should give empty properties",
                Main.loadProperties(failingStream, "failing stream").isEmpty(), is(true));
    }
}
