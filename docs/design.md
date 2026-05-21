# 设计文档

## 1. 项目概述

本项目通过读取 MNIST 原始 IDX 图像文件，将每个像素视为图节点，构建邻居间权重边，并使用 Union-Find 结构完成阈值图分割，最后输出 ASCII 可视化结果。

## 1.1 附加可视化图表

以下图表补充了项目的类关系与处理流程：

- `docs/sequence_diagram.svg`：类交互顺序图，展示 `Main`, `MNISTImageReader`, `ImageSegmenter`, `UnionFind`, `AsciiSegmentPrinter` 的调用关系。
- `docs/pipeline_flowchart.svg`：分割处理流程图，展示从 IDX 解析到 ASCII 输出的核心步骤。

![Sequence Diagram](sequence_diagram.svg)

![Pipeline Flowchart](pipeline_flowchart.svg)

## 2. 核心类

- `MNISTImageReader`
  - 使用 `DataInputStream` 读取 IDX 文件头。
  - 解析图像数量、行数、列数，并按字节顺序读取每张图像。

- `UnionFind`
  - 实现路径压缩和按秩合并。
  - 用于将相似像素连通成段。

- `ImageSegmenter`
  - 构建像素图中水平和垂直邻居的边。
  - 将边按权重排序。
  - 采用阈值选择边，按照 Kruskal 风格执行并查集合并。
  - 生成每个像素的段标签。

- `AsciiSegmentPrinter`
  - 将段标签映射为可打印字符。
  - 输出 28x28 的 ASCII 画面。

- `SegmenterPerformanceTest`
  - 处理 10,000 张 MNIST 图像。
  - 打印签名、总运行时间和平均段数。

## 3. 类之间的交互（顺序图）

1. `Main` 或 `SegmenterPerformanceTest` 启动程序。
2. `MNISTImageReader` 读取并返回原始图像列表。
3. `ImageSegmenter.segmentImage(...)` 接收单张图像数据。
4. `ImageSegmenter` 构建 `Edge[]`，排序后调用 `UnionFind.union(...)`。
5. `ImageSegmenter` 生成像素段标签并返回 `Result`。
6. `AsciiSegmentPrinter` 根据标签输出 ASCII 画面。

## 4. 设计要点

- 使用手工解析而不是高阶图像库。
- 使用矩阵坐标到一维索引的映射：`index = y * cols + x`。
- 仅建立向右与向下边，避免重复。
- 阈值分割策略简洁且符合项目要求。
