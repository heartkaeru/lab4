package files;

import java.util.Objects;

public class ArchiveFile extends File {
    private final int fileCount;
    private final double compressionRatio;

    public ArchiveFile(String name, long size, int fileCount, double compressionRatio) {
        super(name, size);
        if (fileCount < 0 || !Double.isFinite(compressionRatio)
                || compressionRatio < 0 || compressionRatio > 1) {
            throw new IllegalArgumentException("Число файлов должно быть неотрицательным, сжатие должно быть от 0 до 1");
        }
        this.fileCount = fileCount;
        this.compressionRatio = compressionRatio;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", файлов внутри: " + fileCount + ", сжатие: " + compressionRatio;
    }

    @Override
    public boolean equals(Object object) {
        if (!super.equals(object)) return false;
        ArchiveFile file = (ArchiveFile) object;
        return fileCount == file.fileCount
                && Double.compare(compressionRatio, file.compressionRatio) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fileCount, compressionRatio);
    }
}
