package files;

import java.util.Objects;

public class ImageFile extends File {
    private final int width;
    private final int height;

    public ImageFile(String name, long size, int width, int height) {
        super(name, size);
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Ширина и высота должны быть положительными");
        }
        this.width = width;
        this.height = height;
    }

    public long getTotalPixels() {
        return (long) width * height;
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", разрешение: " + width + "x" + height;
    }

    @Override
    public boolean equals(Object object) {
        if (!super.equals(object)) return false;
        ImageFile file = (ImageFile) object;
        return width == file.width && height == file.height;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), width, height);
    }
}
