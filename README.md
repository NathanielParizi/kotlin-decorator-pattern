# Decorator in Kotlin

**Pattern type:** Structural (GoF).

Wrap a byte stream in compression and buffering. Closing the outer wrapper flushes bytes and finalizes gzip.

## Design tradeoff

Wrappers can be composed independently. Their ordering and closing behavior matter.

## Big O complexity

For n bytes the fixed-window compressor uses O(n) time and the in-memory output takes O(n) space.

## Run the example and tests

With the Kotlin/JVM command-line compiler and a JDK installed, run

```sh
kotlinc DecoratorExample.kt PatternTest.kt -d example.jar
kotlin -classpath example.jar DecoratorExampleKt
kotlin -classpath example.jar PatternTest
```

Example output

```text
31
```
