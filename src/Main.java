import java.io.*;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Загрузка изображений ===");
        createSampleUrlsFile();

        String imageFolder = "images/";
        createFolder(imageFolder);

        List<String> urls = readUrlsFromFile("urls.txt");

        for (int i = 0; i < urls.size(); i++) {
            String url = urls.get(i);
            System.out.println("Скачивание " + (i + 1) + " из " + urls.size() + ": " + url);

            // автоматически определяем расширение файла
            String extension = getExtension(url);
            String fileName = imageFolder + "image_" + (i + 1) + extension;

            downloadFile(url, fileName);
        }

        System.out.println("=== Загрузка завершена ===");
    }

    private static void createSampleUrlsFile() {
        File urlFile = new File("urls.txt");
        if (!urlFile.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter("urls.txt"))) {
                writer.println("https://i.pinimg.com/736x/cc/0c/50/cc0c50d5c9b34a24e5a011a8ac29f156.jpg");
                writer.println("https://i.pinimg.com/236x/ce/55/12/ce551256a0de3e16db1168c60f0f86f8.jpg");
                writer.println("https://i.pinimg.com/736x/a1/a3/5c/a1a35ccf3eb15aeb5314a09d178a4bd4.jpg");
            } catch (IOException e) {
                System.out.println("Ошибка при создании файла urls.txt: " + e.getMessage());
            }
        }
    }

    private static void createFolder(String folderName) {
        File fold = new File(folderName);
        if (!fold.exists()) {
            fold.mkdirs();
            System.out.println("Создана папка: " + folderName);
        }
    }

    private static List<String> readUrlsFromFile(String filename) {
        List<String> urls = new ArrayList<>();

        try {
            File file = new File(filename);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String url = scanner.nextLine().trim();
                if (!url.isEmpty() && !url.startsWith("#")) {
                    urls.add(url);
                }
            }
            scanner.close();

            System.out.println("Найдено URL: " + urls.size());

        } catch (FileNotFoundException e) {
            System.out.println("Файл " + filename + " не найден");
        }

        return urls;
    }

    private static String getExtension(String url) {

        if (url.toLowerCase().contains(".png")) return ".png";
        if (url.toLowerCase().contains(".jpeg")) return ".jpeg";
        if (url.toLowerCase().contains(".jpg")) return ".jpg";
        if (url.toLowerCase().contains(".webp")) return ".webp";
        return ".jpg";
    }

    private static void downloadFile(String fileUrl, String fileName) {
        try {
            System.out.println("Загрузка: " + fileName);

            URL url = new URL(fileUrl);
            ReadableByteChannel channel = Channels.newChannel(url.openStream());
            FileOutputStream output = new FileOutputStream(fileName);
            output.getChannel().transferFrom(channel, 0, Long.MAX_VALUE);
            output.close();
            channel.close();

            System.out.println("Успешно: " + fileName);

        } catch (Exception e) {
            System.out.println("Ошибка: " + fileName + " - " + e.getMessage());
        }
    }
}