// Scala 3 联合类型示例
@main
def main(): Unit =
  // 使用联合类型
  val str: String | Int = "hello"
  println(s"字符串值: $str")

  val num: String | Int = 42
  println(s"数值: $num")

  // 联合类型的模式匹配
  def describe(value: String | Int): String = value match
    case s: String => s"字符串: $s, 长度=${s.length}"
    case i: Int => s"整数: $i, 平方=${i * i}"
  println(describe("world"))
  println(describe(10))

  // 联合类型与函数参数
  def process(value: String | Int | Boolean): String = value match
    case s: String => s"字符串: $s"
    case i: Int => s"整数: $i"
    case b: Boolean => s"布尔: $b"
  println(process(true))
  println(process(123))

  // 联合类型作为返回类型
  def findUser(id: Int): User | NotFound =
    if id > 0 then User(id, "User" + id) else NotFound("User not found")

  val result1 = findUser(1)
  val result2 = findUser(-1)
  println(s"查找结果1: $result1")
  println(s"查找结果2: $result2")

  // 使用 Union 类型别名
  type ID = String | Int
  val id1: ID = "abc123"
  val id2: ID = 999
  println(s"ID1: $id1, ID2: $id2")

// 联合类型的模式匹配
def processValue(value: String | Int): String = value match
  case s: String => s"String: $s"
  case i: Int => s"Int: $i"

class User(val id: Int, val name: String)
class NotFound(val message: String)
