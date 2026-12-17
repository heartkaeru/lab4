package files;

import java.util.Objects;

public class TextFile extends File {
    private final int lineCount;
    private final String encoding;

    public TextFile(String name, long size, int lineCount, String encoding) {
        super(name, size);
        if (lineCount < 0 || encoding == null || encoding.trim().isEmpty()) {
            throw new IllegalArgumentException("Число строк не может быть отрицательным, кодировка не должна быть пустой");
        }
        this.lineCount = lineCount;
        this.encoding = encoding;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", строк: " + lineCount + ", кодировка: " + encoding;
    }

    @Override
    public boolean equals(Object object) {
        if (!super.equals(object)) return false;
        TextFile file = (TextFile) object;
        return lineCount == file.lineCount && encoding.equals(file.encoding);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), lineCount, encoding);
    }
}
