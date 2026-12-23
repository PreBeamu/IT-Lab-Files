@main def main(): Unit =
  val f: Int => Int = x => x+1 
  //หรือ val f = (x: Int) => ???
  val g: Int => Int = x => x*x
  //หรือ val g = (x: Int) => ???

  val builtInCompose = f.compose(g)  // เหมือน f(g(x)) -> ทำหลังไปหน้า
  val builtInAndThen = f.andThen(g)  // เหมือน g(f(x)) -> ทำหน้าไปหลัง (Natural reading)

  println(builtInCompose(5)) // (5^2) + 1 = 26
  println(builtInAndThen(5)) // (5+1)^2 = 36


def msg = "I was compiled by Scala 3. :)"
