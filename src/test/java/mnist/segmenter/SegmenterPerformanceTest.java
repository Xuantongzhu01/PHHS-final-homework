package mnist.segmenter;

import java.io.IOException;

public class SegmenterPerformanceTest {
    public static void main(String[] args) {
        System.out.println("Signature: Xuantong Zhu");
        String path = args.length > 0 ? args[0] : "train-images-idx3-ubyte";
        int targetCount = 10000;
        try {
            MNISTImageReader reader = new MNISTImageReader(path);
            int count = Math.min(targetCount, reader.getNumImages());
            System.out.println("Using " + count + " images for performance measurement.");

            long start = System.nanoTime();
            long totalSegments = 0;
            for (int i = 0; i < count; i++) {
                byte[] image = reader.getImage(i);
                ImageSegmenter.Result result = ImageSegmenter.segmentImage(image, reader.getRows(), reader.getCols(), 30);
                totalSegments += result.getComponentCount();
            }
            long elapsedMs = (System.nanoTime() - start) / 1_000_000;
            System.out.println("Total running time: " + elapsedMs + " ms");
            System.out.printf("Average segments per image: %.2f%n", (double) totalSegments / count);
        } catch (IOException e) {
            System.err.println("Failed to execute performance test: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
