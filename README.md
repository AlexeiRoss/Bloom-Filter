# Bloom Filter – Implementation & Optimization

## Overview
This project began as a homework assignment in my Computer Science II (COP3503) course at the University of Central Florida. I expanded upon my original implementation through independent research, focusing on memory efficiency, runtime optimization, maintainability, and data integrity.

Both implementations are included to demonstrate my development process and the application of knowledge acquired beyond the original assignment.

## Implementation Comparison
|------------------------------|-------------------------------------------|
| Original Implementation      | Optimized Implementation                  |
|------------------------------|-------------------------------------------|
| Boolean array                | Memory-efficient BitSet                   |
| O(n) set bit count           | O(1) set bit count                        |
| O(n) fill ratio              | O(1) fill ratio                           |
| Individual bit merging       | Bitwise OR merging                        |
| Limited input validation     | Exception-based validation                |
| No false positive estimation | Occupancy-based false positive estimation |
| Separate hash methods        | Centralized hash generation               |
| Basic documentation          | Expanded technical documentation          |
|------------------------------|-------------------------------------------|

## Source Code
- OriginalBloomFilter.java
- OptimizedBloomFilter.java

## Research & Development
The most important skill I utilized throughout this project was research. Half the battle when troubleshooting any problem is understanding how to research the underlying issue, identify potential solutions, and adapt that information to the specific situation at hand. Knowing how to find and apply information is just as important as knowing how to write the code itself.

## Future Development
- Automated unit testing and performance benchmarking
- Hash function distribution and false positive rate analysis
- Scalable Bloom filter implementation

## References
- Oracle Java Documentation (https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/BitSet  .html)
- Google Java Style Guide (https://google.github.io/styleguide/javaguide.html)
- Network Applications of Bloom Filters: A Survey (https://graphics.stanford.edu/courses/cs321/Private/Rea  dings/bloomfilters.pdf)
- The original hash formulas were provided as part of the COP3503 assignment. Performance improvements are  based on theoretical analysis and have not yet been benchmarked.

Alexei Ross | University of Central Florida
