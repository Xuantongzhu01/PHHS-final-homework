package mnist.segmenter;

public class AsciiSegmentPrinter {
    private static final char[] SYMBOLS = ".0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz@#%&*+?".toCharArray();

    public static void print(ImageSegmenter.Result result, int rows, int cols) {
        int[] componentId = result.getComponentId();
        char[] mapping = buildMapping(result.getComponentCount());

        for (int y = 0; y < rows; y++) {
            StringBuilder line = new StringBuilder();
            for (int x = 0; x < cols; x++) {
                int index = y * cols + x;
                int id = componentId[index];
                line.append(mapping[id]);
            }
            System.out.println(line);
        }
    }

    private static char[] buildMapping(int componentCount) {
        char[] map = new char[componentCount];
        for (int i = 0; i < componentCount; i++) {
            map[i] = SYMBOLS[i % SYMBOLS.length];
        }
        return map;
    }
}
