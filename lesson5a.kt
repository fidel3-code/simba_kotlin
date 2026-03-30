fun main() {

    // OOP-Object Oriented Programming
    // It is a way to organize code using objects 

    var myobject=Person()
    myobject.speak()
    myobject.eat()
    myobject.walk()
    
}

class Person{

    // state of class person
    var name: String = "Fidell"
    var age: Int = 20

    // behaviour of class person
    fun speak() {
        println("The person $name can speak")
    }
    fun eat(){
        println("The person $name can eat and is $age years old")
    }
    fun walk(){
        println("The person $name can walk")
    }
    
}