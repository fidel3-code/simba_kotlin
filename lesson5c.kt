fun main() {

    var dogObject=Dog()
    dogObject.eat()
    dogObject.bark()
    println(dogObject.name)
    
}

// Inheritance-child class inherits properties and behaviour of the parent class
// Animall is the super class(parent class))
open class Animal{
    var name:String="Tom"
    fun eat(){
        println("The animal can eat")
    }
}

// Dog is the sub class(child class)
class Dog:Animal(){
    fun bark(){
        println("The dog can bark")
    }
}