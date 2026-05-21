package mnist.segmenter;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class ImageSegmenter {
    public static class Result {
        private final int[] componentId;
        private final int componentCount;

        public Result(int[] componentId, int componentCount) {
            this.componentId = componentId;
            this.componentCount = componentCount;
        }

        public int[] getComponentId() {
            return componentId;
        }

        public int getComponentCount() {
            return componentCount;
        }
    }

    public static Result segmentImage(byte[] image, int rows, int cols, int threshold) {
        int pixelCount = rows * cols;
        if (image.length != pixelCount) {
            throw new IllegalArgumentException("Expected image length " + pixelCount + " but got " + image.length);
        }

        Edge[] edges = buildEdges(image, rows, cols);
        Arrays.sort(edges);

        UnionFind unionFind = new UnionFind(pixelCount);
        for (Edge edge : edges) {
            if (edge.weight > threshold) {
                break;
            }
            unionFind.union(edge.u, edge.v);
        }

        int[] componentId = new int[pixelCount];
        Map<Integer, Integer> mapping = new HashMap<>();
        int nextId = 0;
        for (int i = 0; i < pixelCount; i++) {
            int root = unionFind.find(i);
            Integer mapped = mapping.get(root);
            if (mapped == null) {
                mapped = nextId;
                mapping.put(root, nextId);
                nextId++;
            }
            componentId[i] = mapped;
        }

        return new Result(componentId, nextId);
    }

    private static Edge[] buildEdges(byte[] image, int rows, int cols) {
        int width = cols;
        int height = rows;
        Edge[] edges = new Edge[(width - 1) * height + (height - 1) * width];
        int cursor = 0;

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int index = y * width + x;
                if (x + 1 < width) {
                    int neighbor = index + 1;
                    int weight = Math.abs(MNISTImageReader.unsignedByte(image[index]) - MNISTImageReader.unsignedByte(image[neighbor]));
                    edges[cursor++] = new Edge(index, neighbor, weight);
                }
                if (y + 1 < height) {
                    int neighbor = index + width;
                    int weight = Math.abs(MNISTImageReader.unsignedByte(image[index]) - MNISTImageReader.unsignedByte(image[neighbor]));
                    edges[cursor++] = new Edge(index, neighbor, weight);
                }
            }
        }

        if (cursor != edges.length) {
            throw new IllegalStateException("Unexpected edge count: " + cursor + " expected " + edges.length);
        }

        return edges;
    }

    private static class Edge implements Comparable<Edge> {
        private final int u;
        private final int v;
        private final int weight;

        private Edge(int u, int v, int weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }

        @Override
        public int compareTo(Edge other) {
            return Integer.compare(weight, other.weight);
        }
    }
}
