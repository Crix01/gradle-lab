package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.Properties;
import java.util.Scanner;

public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        logger.info("Программа запущена");

        try (InputStream input = Main.class.getClassLoader()
                .getResourceAsStream("build-passport.properties")) {
            if (input != null) {
                Properties props = new Properties();
                props.load(input);
                logger.info("Build passport: {}", props);

                String buildNumber = props.getProperty("build.number", "unknown");
                String gitCommit = props.getProperty("build.git.commit", "unknown");
                logger.info("Build number: {}, Git commit: {}", buildNumber, gitCommit);
            } else {
                logger.warn("build-passport.properties not found");
            }
        } catch (Exception e) {
            logger.error("Failed to read build passport", e);
        }

        System.out.print("Введите строку: ");
        Scanner scanner = new Scanner(System.in);
        String inputLine = scanner.nextLine();

        String reversed = StringProcessor.reverse(inputLine);

        logger.info("Исходная строка: {}", inputLine);
        logger.info("Перевернутая строка: {}", reversed);

        logger.info("Программа завершена");
    }
}