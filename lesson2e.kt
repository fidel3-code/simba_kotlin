// When statement-use when you dont want to write too many if else if statements

fun main() {

    var marks=40

    when(marks){
        // Ranges

        in 1..30->println("Below average")
        in 31..50->println("Average")
        in 51..70->println("Above Average")
        in 71..100->println("You passed")

        else->println("Invalid marks")
    }

    val day=4

    val result=when(day){
        1->"Monday"
        2->"Tuesday"
        3->"Wednesday"
        4->"Thursday"
        5->"Friday"
        6->"Saturday"
        7->"Sunday"
        else->"Invalid day"
    }
    println(result)
    
    
}