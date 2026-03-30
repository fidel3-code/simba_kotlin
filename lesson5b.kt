fun main() {

    var square=Square()
    square.areaOfSquare(5)
    square.perimeterOfSquare(5)

    
}

class Square{
    fun areaOfSquare(side: Int){
        
        var area=side*side
        println("The area of the square is $area")
    }

    fun perimeterOfSquare(side: Int){
        
        var perimeter=side*4
        println("The perimeter of the square is $perimeter")}
        
    }
