package mnist.segmenter;

import java.io.IOException;

public class Main {
    private static final int DEFAULT_THRESHOLD = 30;
    private static final String DEFAULT_DATA_FILE = "train-images-idx3-ubyte";

    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : DEFAULT_DATA_FILE;
        try {
            MNISTImageReader reader = new MNISTImageReader(path);
            System.out.println("MNIST file loaded: " + path);
            System.out.println("Images: " + reader.getNumImages() + ", Size: " + reader.getRows() + "x" + reader.getCols());
            byte[] firstImage = reader.getImage(0);
            ImageSegmenter.Result result = ImageSegmenter.segmentImage(firstImage, reader.getRows(), reader.getCols(), DEFAULT_THRESHOLD);
            System.out.println("ASCII segmentation result for image 0 (threshold=" + DEFAULT_THRESHOLD + "):");
            AsciiSegmentPrinter.print(result, reader.getRows(), reader.getCols());
            System.out.println("Segment count: " + result.getComponentCount());
        } catch (IOException e) {
            System.err.println("Unable to read MNIST file: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
