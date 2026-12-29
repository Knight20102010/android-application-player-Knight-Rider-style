package org.gradle.wrapper;

import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Small, auditable Gradle bootstrapper (the official Gradle wrapper jar was not available
 *  in the artifact environment). It downloads only the pinned Gradle ZIP referenced by
 *  gradle-wrapper.properties, extracts it to ~/.gradle/wrapper/dists/kittkarr, and runs it.
 */
public final class GradleWrapperMain {
    private GradleWrapperMain() {}

    public static void main(String[] args) throws Exception {
        Path root = Paths.get(".").toAbsolutePath().normalize();
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(root.resolve("gradle/wrapper/gradle-wrapper.properties"))) {
            props.load(in);
        }
        String url = props.getProperty("distributionUrl");
        if (!"https://services.gradle.org/distributions/gradle-8.9-bin.zip".equals(url)) {
            throw new SecurityException("Unexpected Gradle distribution URL: " + url);
        }
        Path dir = Paths.get(System.getProperty("user.home"), ".gradle", "wrapper", "dists", "kittkarr");
        Path install = dir.resolve("gradle-8.9");
        boolean windows = System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("win");
        Path bin = install.resolve("bin").resolve(windows ? "gradle.bat" : "gradle");
        if (!Files.isRegularFile(bin)) {
            Files.createDirectories(dir);
            Path zip = dir.resolve("gradle-8.9-bin.zip");
            if (!Files.isRegularFile(zip)) {
                System.out.println("Downloading Gradle 8.9 from services.gradle.org ...");
                URLConnection connection = new URL(url).openConnection();
                connection.setConnectTimeout(60000);
                connection.setReadTimeout(60000);
                Path tmp = dir.resolve("gradle-download.tmp");
                try (InputStream in = connection.getInputStream()) {
                    Files.copy(in, tmp, StandardCopyOption.REPLACE_EXISTING);
                    Files.move(tmp, zip, StandardCopyOption.REPLACE_EXISTING);
                }
            }
            System.out.println("Extracting Gradle 8.9 ...");
            try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(zip))) {
                ZipEntry entry;
                while ((entry = zis.getNextEntry()) != null) {
                    Path dest = dir.resolve(entry.getName()).normalize();
                    if (!dest.startsWith(dir)) throw new IOException("Unsafe ZIP entry");
                    if (entry.isDirectory()) Files.createDirectories(dest);
                    else {
                        Files.createDirectories(dest.getParent());
                        Files.copy(zis, dest, StandardCopyOption.REPLACE_EXISTING);
                    }
                    zis.closeEntry();
                }
            }
            if (!windows) bin.toFile().setExecutable(true);
        }
        if (!Files.isRegularFile(bin)) throw new IOException("Gradle ZIP was not extracted correctly.");
        ArrayList<String> command = new ArrayList<>();
        command.add(bin.toAbsolutePath().toString());
        Collections.addAll(command, args);
        Process process = new ProcessBuilder(command).directory(root.toFile()).inheritIO().start();
        System.exit(process.waitFor());
    }
}
