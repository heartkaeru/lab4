package files;

import java.util.Objects;

public class File {
    private final String name;
    private final long size;

    public File(String name, long size) {
        if (name == null || name.trim().isEmpty() || size < 0) {
            throw new IllegalArgumentException("Имя файла не должно быть пустым, размер не может быть отрицательным");
        }
        this.name = name;
        this.size = size;
    }

    public long getSize() {
        return size;
    }

    public String getDescription() {
        return "Файл: " + name + ", размер: " + size + " байт";
    }

    @Override
    public String toString() {
        return getDescription();
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        File file = (File) object;
        return size == file.size && Objects.equals(name, file.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size);
    }
}
