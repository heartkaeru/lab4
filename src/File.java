import java.util.Objects;

public class File {
    private String name;
    private long size;

    public File(String name, long size){
        this.name = name;
        this.size = size;
    }

    public String getDescription() {
        return "Файл: " + name + ", размер: " + size + " байт";
    }

    public long getSize() {
        return size;
    }

    @Override
    public String toString() {
        return "File{" +
                "name='" + name + '\'' +
                ", size=" + size +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        File file = (File) o;
        return size == file.size && Objects.equals(name, file.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size);
    }
}

class TextFile extends File {
    private int lineCount;
    private String encoding;

    public TextFile(String name, long size, int lineCount, String encoding){
        super(name, size);
        this.lineCount = lineCount;
        this.encoding = encoding;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", строк: " + lineCount + ", кодировка: " + encoding;
    }

    @Override
    public String toString() {
        return "TextFile{" +
                "lineCount=" + lineCount +
                ", encoding='" + encoding + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        TextFile textFile = (TextFile) o;
        return lineCount == textFile.lineCount && Objects.equals(encoding, textFile.encoding);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), lineCount, encoding);
    }
}

class ImageFile extends File {
    private int width;
    private int height;

    public ImageFile(String name, long size,  int width, int height){
        super(name, size);
        this.height = height;
        this.width = width;
    }

    public int getTotalPixels() {
        return width * height;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", разрешение: " + width + "x" + height;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ImageFile imageFile = (ImageFile) o;
        return width == imageFile.width && height == imageFile.height;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), width, height);
    }

    @Override
    public String toString() {
        return "ImageFile{" +
                "width=" + width +
                ", height=" + height +
                '}';
    }
}

class ArchiveFile extends File {
    private int fileCount;
    private double compressionRatio;

    public ArchiveFile(String name, long size, int fileCount, double compressionRatio){
        super(name, size);
        this.compressionRatio = compressionRatio;
        this.fileCount = fileCount;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", файлов внутри: " + fileCount + ", сжатие: " + compressionRatio;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ArchiveFile that = (ArchiveFile) o;
        return fileCount == that.fileCount && Double.compare(compressionRatio, that.compressionRatio) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fileCount, compressionRatio);
    }

    @Override
    public String toString() {
        return "ArchiveFile{" +
                "fileCount=" + fileCount +
                ", compressionRatio=" + compressionRatio +
                '}';
    }

    public static void main(String[] args) {
        File[] files = new File[6];
        files[0] = new TextFile("notes.txt", 1500, 45, "UTF-8");
        files[1] = new TextFile("code.java", 3200, 120, "UTF-8");
        files[2] = new ImageFile("cat.png", 500000, 1920, 1080);
        files[3] = new ImageFile("banner.jpg", 1200000, 3840, 2160);
        files[4] = new ArchiveFile("data.zip", 2000000, 10, 0.65);
        files[5] = new ArchiveFile("backup.rar", 85000000, 140, 0.50);

        long totalSize = 0;

        for (File f : files) {
            System.out.println(f.getDescription());
            System.out.println(f.toString());
            totalSize += f.getSize();
        }

        System.out.println("Общий размер: " + totalSize);
    }
}

