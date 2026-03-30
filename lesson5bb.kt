fun main(args: Array<String>) {

    var circle=Circle()
    circle.areaOfCircle()
    
}

class Circle{
    var pi=3.142
    var radius=7
    fun areaOfCircle(){
        var area=pi*radius*radius
        println("The area of the circle is $area")
    }
}