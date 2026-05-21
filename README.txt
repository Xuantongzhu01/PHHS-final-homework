Engineering Log
===============

Day 1:
- 阅读项目要求并解压 MNIST 数据文件。
- 实现 `MNISTImageReader`，使用 `DataInputStream` 解析 IDX 格式的 16 字节头部。
- 发现 Java 的 `byte` 是有符号的，需要使用 `value & 0xFF` 来恢复像素强度。
- 设计 `UnionFind` 和基于 Kruskal 的图分割流程。

错误与修复：
- 错误：第一次直接把 byte 转为 int，导致负值影响权重计算。
- 根因：Java 原生 byte 类型范围是 -128 到 127。
- 解决：统一使用 `MNISTImageReader.unsignedByte(byte)` 获得 0-255 的像素值。

Day 2:
- 实现 `ImageSegmenter`，构建右、下邻居边并按权重排序。
- 实现 `AsciiSegmentPrinter`，将连通分量映射到可打印字符。
- 编写性能测试 `SegmenterPerformanceTest`，处理 10,000 张图片并输出总运行时间。
- 撰写 `README.md` 和设计说明文档。

下一步：
- 在工程目录下执行一次完整编译和性能测试，确认结果。
