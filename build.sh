#!/bin/bash
set -e
mkdir -p out
javac -d out src/main/java/mnist/segmenter/*.java src/test/java/mnist/segmenter/*.java

echo "Build complete. Run with: java -cp out mnist.segmenter.Main train-images-idx3-ubyte"