fun main(){
    val greeting = birthdayGreeting("Makeen", 10)
    println(greeting)
}
fun birthdayGreeting( name : String, age : Int ): String{
    val name = "My name is $name, I am $age years old"
    return name
}