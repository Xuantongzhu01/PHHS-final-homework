package mnist.segmenter;

import java.io.DataInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;

public class MNISTImageReader {
    private final int numImages;
    private final int rows;
    private final int cols;
    private final byte[][] images;

    public MNISTImageReader(String filePath) throws IOException {
        try (DataInputStream input = new DataInputStream(new FileInputStream(filePath))) {
            int magic = input.readInt();
            if (magic != MAGIC_NUMBER) {
                throw new IOException("Invalid MNIST magic number: " + magic);
            }

            numImages = input.readInt();
            rows = input.readInt();
            cols = input.readInt();
            images = new byte[numImages][];
            int imageSize = rows * cols;

            for (int i = 0; i < numImages; i++) {
                byte[] image = new byte[imageSize];
                input.readFully(image);
                images[i] = image;
            }
        }
    }

    public static final int MAGIC_NUMBER = 2051;

    public int getNumImages() {
        return numImages;
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public byte[] getImage(int index) {
        return Arrays.copyOf(images[index], images[index].length);
    }

    public byte[][] getImages() {
        return images;
    }

    public static int unsignedByte(byte value) {
        return value & 0xFF;
    }
}
