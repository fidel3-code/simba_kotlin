fun main() {

    var catObject=Cat()
    catObject.sleep()
    catObject.meow()

    var rabbitObject=Rabbit()
    rabbitObject.sleep()
    rabbitObject.jump()

    
}

open class Animal{

    fun sleep(){
        println("The animal can sleep")
    }

}

class Cat:Animal(){
    fun meow(){
        println("The cat can meow")
    }


}

class Rabbit:Animal(){
    fun jump(){
        println("The rabbit can jump")
    }

}