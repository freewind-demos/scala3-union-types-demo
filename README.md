# Scala3 联合类型示例

## 简介

展示 Scala 3 的联合类型（Union Types），用 `|` 表示类型 A 或类型 B。

## 基本原理

联合类型 `A | B` 表示值可以是类型 A 或类型 B，这是 Scala 3 引入的强大类型系统特性。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### 什么是联合类型？

联合类型表示一个值可以是多种类型之一：
```scala
val x: String | Int = "hello"  // 可以是 String
val y: String | Int = 42       // 也可以是 Int
```

### 联合类型的优势

1. **替代 Option**：更明确地表示多种可能
2. **类型安全**：编译器保证类型正确
3. **替代Either**：更简洁地表示"或"关系

### 模式匹配联合类型

```scala
def describe(value: String | Int): String = value match
  case s: String => s"字符串: $s"
  case i: Int => s"整数: $i"
```

### 联合类型作为返回类型

```scala
def findUser(id: Int): User | NotFound =
  if id > 0 then User(id, "User" + id) else NotFound("Invalid ID")
```

### 类型别名

```scala
type ID = String | Int
val id: ID = "abc123"  // 可以是字符串
val id2: ID = 999      // 也可以是整数
```

## 关键代码详解

```scala
val str: String | Int = "hello"
```
声明一个可以是 String 或 Int 类型的变量。

```scala
def findUser(id: Int): User | NotFound =
  if id > 0 then User(id, "User" + id) else NotFound("User not found")
```
返回类型可以是 User 或 NotFound，调用者需要处理两种情况。
