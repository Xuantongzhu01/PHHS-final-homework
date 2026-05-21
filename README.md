# MNIST Image Segmentation Project

This Java project reads raw MNIST IDX image data, builds a pixel graph, performs threshold-based segmentation using Union-Find, and prints ASCII output for the first image.

## Files
- `src/main/java/mnist/segmenter/MNISTImageReader.java` - raw IDX parser using `DataInputStream`
- `src/main/java/mnist/segmenter/UnionFind.java` - union-find data structure
- `src/main/java/mnist/segmenter/ImageSegmenter.java` - graph construction and segmentation logic
- `src/main/java/mnist/segmenter/AsciiSegmentPrinter.java` - ASCII visualization
- `src/main/java/mnist/segmenter/Main.java` - sample runner for the first image
- `src/test/java/mnist/segmenter/SegmenterPerformanceTest.java` - runtime test for 10,000 images
- `train-images-idx3-ubyte` - MNIST raw image file
- `docs/sequence_diagram.svg` - class interaction sequence diagram
- `docs/pipeline_flowchart.svg` - segmentation pipeline flowchart

## Build and Run

Compile all Java classes:
```bash
mkdir -p out
javac -d out src/main/java/mnist/segmenter/*.java src/test/java/mnist/segmenter/*.java
```

Run the sample segmentation:
```bash
java -cp out mnist.segmenter.Main train-images-idx3-ubyte
```

Run the performance test:
```bash
java -cp out mnist.segmenter.SegmenterPerformanceTest train-images-idx3-ubyte
```

## Notes
- No high-level image libraries are used.
- Data is manually parsed using `DataInputStream`.
- Graph edges are built from adjacent pixels and sorted by weight.
- Segmentation is performed with a Kruskal-like threshold union.
# PHHS-
