
package com.example.filemanagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.IOException;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.NoSuchFileException;

import java.nio.file.attribute.BasicFileAttributes;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("TP 12 : Gestion des fichiers en Java");
        System.out.println("====================================");

        try {
            Files.createDirectories(Paths.get("data"));
        } catch (IOException e) {
            System.err.println("Erreur de création du dossier data : " + e.getMessage());
            return;
        }

        // 1. Lecture avec BufferedReader
        System.out.println("\n--- 1. Lecture avec BufferedReader ---");
        readFileWithBufferedReader("data/employees.txt");

        // 2. Écriture avec BufferedWriter
        System.out.println("\n--- 2. Écriture avec BufferedWriter ---");
        writeFileWithBufferedWriter(
            "data/output.txt",
            "Bonjour, voici un fichier de test."
        );

        // 3. Écriture avec PrintWriter
        System.out.println("\n--- 3. Écriture avec PrintWriter ---");
        writeWithPrintWriter("data/report.txt");

        // 4. Lecture avec Files
        System.out.println("\n--- 4. Lecture avec Files ---");
        readWithFilesApi("data/employees.txt");

        // 5. Écriture avec Files
        System.out.println("\n--- 5. Écriture avec Files ---");
        writeWithFilesApi(
            "data/nio_output.txt",
            "Fichier créé avec l'API Files."
        );

        // 6. Copie de fichier
        System.out.println("\n--- 6. Copie de fichier ---");
        copyFile(
            "data/employees.txt",
            "data/employees_backup.txt"
        );

        // 7. Déplacement de fichier
        System.out.println("\n--- 7. Déplacement de fichier ---");
        moveFile(
            "data/nio_output.txt",
            "data/moved_output.txt"
        );

        // 8. Suppression de fichier
        System.out.println("\n--- 8. Suppression de fichier ---");
        deleteFile("data/moved_output.txt");

        // 9. Lecture binaire
        System.out.println("\n--- 9. Lecture binaire ---");
        readBinaryFile("data/test.jpg");

        // 10. Écriture binaire
        System.out.println("\n--- 10. Écriture binaire ---");
        copyBinaryImage(
            "data/test.jpg",
            "data/copy_binary.bin"
        );

        // 11. Métadonnées
        System.out.println("\n--- 11. Métadonnées ---");
        getFileMetadata("data/employees.txt");

        System.out.println("\n====================================");
        System.out.println("Fin du TP 12 !");
        System.out.println("====================================");
    }

    // 1. Lecture avec FileReader et BufferedReader
    public static void readFileWithBufferedReader(String filePath) {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture du fichier : "
                    + e.getMessage());
        }
    }

    // 2. Écriture avec FileWriter et BufferedWriter
    public static void writeFileWithBufferedWriter(
            String filePath, String content) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {

            bw.write(content);
            bw.newLine();
            bw.write("Ligne ajoutée avec succès.");

            System.out.println("Fichier écrit avec succès.");

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture du fichier : "
                    + e.getMessage());
        }
    }

    // 3. Écriture formatée avec PrintWriter
    public static void writeWithPrintWriter(String filePath) {

        try (PrintWriter pw = new PrintWriter(
                new FileOutputStream(filePath))) {

            pw.println("=== Rapport des employés ===");
            pw.printf("Nom: %s, Âge: %d, Poste: %s%n",
                    "Alice", 25, "Engineer");
            pw.printf("Nom: %s, Âge: %d, Poste: %s%n",
                    "Bob", 30, "Manager");
            pw.println("Fin du rapport.");

            if (pw.checkError()) {
                System.err.println("Une erreur est survenue pendant l'écriture.");
            } else {
                System.out.println("Rapport créé avec succès.");
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture : "
                    + e.getMessage());
        }
    }

    // 4. Lecture avec l'API Files
    public static void readWithFilesApi(String filePath) {

        try {

            Path path = Paths.get(filePath);

            for (String line : Files.readAllLines(
                    path, StandardCharsets.UTF_8)) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture : "
                    + e.getMessage());
        }
    }

    // 5. Écriture avec l'API Files
    public static void writeWithFilesApi(
            String filePath, String content) {

        try {

            Path path = Paths.get(filePath);

            Files.write(path, content.getBytes(StandardCharsets.UTF_8));

            System.out.println("Fichier écrit avec succès : " + filePath);

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture : "
                    + e.getMessage());
        }
    }

    // 6. Copie de fichier
    public static void copyFile(String source, String destination) {

        try {

            Path sourcePath = Paths.get(source);
            Path destPath = Paths.get(destination);

            Files.copy(
                sourcePath,
                destPath,
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Fichier copié de " + source
                    + " vers " + destination);

        } catch (IOException e) {
            System.err.println("Erreur lors de la copie : "
                    + e.getMessage());
        }
    }

    // 7. Déplacement de fichier
    public static void moveFile(String source, String destination) {

        try {

            Path sourcePath = Paths.get(source);
            Path destPath = Paths.get(destination);

            Files.move(
                sourcePath,
                destPath,
                StandardCopyOption.REPLACE_EXISTING
            );

            System.out.println("Fichier déplacé de " + source
                    + " vers " + destination);

        } catch (IOException e) {
            System.err.println("Erreur lors du déplacement : "
                    + e.getMessage());
        }
    }

    // 8. Suppression de fichier
    public static void deleteFile(String filePath) {

        try {

            Path path = Paths.get(filePath);

            if (Files.exists(path)) {

                Files.delete(path);

                System.out.println("Fichier supprimé : " + filePath);

            } else {

                System.out.println("Le fichier n'existe pas : " + filePath);
            }

        } catch (NoSuchFileException e) {
            System.err.println("Le fichier a été supprimé entre-temps : "
                    + e.getMessage());

        } catch (IOException e) {
            System.err.println("Erreur lors de la suppression : "
                    + e.getMessage());
        }
    }

    // 9. Lecture de fichier binaire
    public static void readBinaryFile(String filePath) {

        try (BufferedInputStream bis = new BufferedInputStream(
                new FileInputStream(filePath))) {

            byte[] buffer = new byte[1024];

            int bytesRead;
            long totalBytes = 0;

            while ((bytesRead = bis.read(buffer)) != -1) {
                totalBytes += bytesRead;
            }

            System.out.println("Fichier binaire lu : " + filePath);
            System.out.println("Taille totale : " + totalBytes + " octets");

        } catch (IOException e) {
            System.err.println("Erreur lors de la lecture binaire : "
                    + e.getMessage());
        }
    }

    // 10. Écriture de fichier binaire
    public static void writeBinaryFile(String filePath, byte[] data) {

        try (BufferedOutputStream bos = new BufferedOutputStream(
                new FileOutputStream(filePath))) {

            bos.write(data);
            bos.flush();

            System.out.println("Fichier binaire écrit : " + filePath);
            System.out.println("Taille écrite : " + data.length + " octets");

        } catch (IOException e) {
            System.err.println("Erreur lors de l'écriture binaire : "
                    + e.getMessage());
        }
    }

    // Copie des octets de l'image vers un autre fichier
    public static void copyBinaryImage(String source, String destination) {

        try {

            byte[] data = Files.readAllBytes(Paths.get(source));

            writeBinaryFile(destination, data);

        } catch (IOException e) {
            System.err.println("Impossible de copier le fichier binaire : "
                    + e.getMessage());
        }
    }

    // 11. Récupération des métadonnées
    public static void getFileMetadata(String filePath) {

        try {

            Path path = Paths.get(filePath);

            BasicFileAttributes attrs = Files.readAttributes(
                path,
                BasicFileAttributes.class
            );

            System.out.println("=== Métadonnées du fichier : "
                    + filePath + " ===");

            System.out.println("Taille : " + attrs.size() + " octets");

            System.out.println("Dernière modification : "
                    + attrs.lastModifiedTime().toInstant());

            System.out.println("Est un répertoire : "
                    + attrs.isDirectory());

            System.out.println("Est un fichier : "
                    + attrs.isRegularFile());

        } catch (IOException e) {
            System.err.println("Erreur lors de la récupération des métadonnées : "
                    + e.getMessage());
        }
    }
}
