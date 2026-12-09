# 以 LinkedList 實作的泛型佇列

這個專案是一份物件導向練習：用 `java.util.LinkedList` 當底層，做一個先進先出（FIFO）的泛型佇列，並附上一支示範主程式與 JUnit 4 測試。沒有使用 Maven 或 Gradle，直接用 `javac` / `java` 編譯與執行。

## 目錄

```
src/queue/LinkedListQueue.java        佇列本體（enqueue、dequeue、isEmpty、size）
src/queue/Person.java                 示範與測試用的自訂物件（姓名、年齡）
src/queue/LinkedListQueueDemo.java    示範主程式，不需要輸入
test/queue/LinkedListQueueTest.java   JUnit 4 單元測試
.github/workflows/queue-tests.yml     在 pull request 上編譯並跑測試
```

四個類別都在套件 `queue`。`LinkedListQueue` 與 `Person` 維持原本的套件私有（沒有 `public`），示範程式與測試放在同一個套件才能使用它們。

## 各程式在做什麼

`LinkedListQueue<T>` 用 `LinkedList` 模擬佇列：

- `enqueue` 把元素加到尾端
- `dequeue` 取出並移除頭端元素；佇列是空的時回傳 `null`
- `isEmpty` 判斷是否沒有元素
- `size` 回傳元素個數

`Person` 只保存姓名與年齡，`toString` 格式為 `Person{name='...', age=...}`。

`LinkedListQueueDemo` 依序示範兩件事，然後印出結果：

1. 整數佇列依序放入 10、20，再依序取出，最後印出是否為空。
2. 放入 `Person("Alice", 25)` 與 `Person("Bob", 30)`，再依序取出。

`LinkedListQueueTest` 用 JUnit 4 檢查整數、字串與 `Person` 的進出佇列，以及 `isEmpty`、`size`。

## 編譯與執行示範程式

不需要額外套件。在專案根目錄執行：

```bash
javac -d out src/queue/LinkedListQueue.java src/queue/Person.java src/queue/LinkedListQueueDemo.java
java -cp out queue.LinkedListQueueDemo
```

預期輸出：

```
10
20
true
Person{name='Alice', age=25}
Person{name='Bob', age=30}
```

## 編譯與執行測試

測試使用 JUnit 4（`org.junit.Test`、`org.junit.Assert`）。與 GitHub Actions 相同，下載 JUnit Platform Console Standalone 1.10.2（內含可執行 JUnit 4 的 Vintage 引擎）：

```bash
mkdir -p libs out
curl -L -o libs/junit-platform-console-standalone.jar \
  https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar

javac -cp libs/junit-platform-console-standalone.jar -d out \
  src/queue/*.java test/queue/*.java

java -jar libs/junit-platform-console-standalone.jar \
  -cp "libs/junit-platform-console-standalone.jar:out" --scan-classpath
```

`libs/` 與 `out/` 已列入 `.gitignore`，不要提交。
