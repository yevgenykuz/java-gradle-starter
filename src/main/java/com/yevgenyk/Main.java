package com.yevgenyk;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main class template.
 *
 * @author Yevgeny Kuznetsov
 * @since 1.0.0, 19 August 2019
 **/
public final class Main {

    /** Properties File name. */
    public static final String PROPERTIES_FILE = "temp.properties";
    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    /**
     * Main function.
     * @param args The arguments
     */
    public static void main(final String[] args) {
        final Properties properties = loadPropertiesFromFile(PROPERTIES_FILE);
        properties.forEach((k, v) -> LOG.info("{}={}", k, v));
    }

    /**
     * Loads properties from a file on the classpath.
     *
     * @param fileName The classpath resource to load the properties from
     * @return The loaded properties, empty if the file is missing or can't be read
     */
    public static Properties loadPropertiesFromFile(final String fileName) {
        final InputStream resourceAsStream = Thread.currentThread().getContextClassLoader()
                .getResourceAsStream(fileName);
        if (resourceAsStream == null) {
            LOG.error("Properties file not found on the classpath: {}", fileName);
            return new Properties();
        }
        return loadProperties(resourceAsStream, fileName);
    }

    /**
     * Loads properties from a stream and closes it.
     *
     * @param inputStream The stream to load the properties from
     * @param sourceName The name of the stream's source, for logging
     * @return The loaded properties, empty if the stream can't be read
     */
    static Properties loadProperties(final InputStream inputStream, final String sourceName) {
        final Properties properties = new Properties();
        try (inputStream) {
            properties.load(inputStream);
        } catch (IOException e) {
            LOG.error("Unable to load properties from: {}", sourceName, e);
        }
        return properties;
    }

    private Main() {
        // This class shouldn't be instantiated
    }
}
