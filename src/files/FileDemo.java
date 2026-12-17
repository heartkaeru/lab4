package files;

public class FileDemo {
    public static void main(String[] args) {
        File[] files = {
                new TextFile("notes.txt", 1500, 45, "UTF-8"),
                new TextFile("code.java", 3200, 120, "UTF-8"),
                new ImageFile("cat.png", 500000, 1920, 1080),
                new ImageFile("banner.jpg", 1200000, 3840, 2160),
                new ArchiveFile("data.zip", 2000000, 10, 0.65),
                new ArchiveFile("backup.rar", 85000000, 140, 0.50)
        };

        long totalSize = 0;
        for (File file : files) {
            // Для каждого объекта вызывается описание его фактического типа.
            System.out.println(file.getDescription());
            System.out.println(file.toString());
            totalSize += file.getSize();
        }

        System.out.println("Общий размер файлов: " + totalSize + " байт");
        File first = files[0];
        File same = new TextFile("notes.txt", 1500, 45, "UTF-8");
        System.out.println("Одинаковые файлы: " + first.equals(same));
        System.out.println("Одинаковые хэш-коды: " + (first.hashCode() == same.hashCode()));
    }
}
