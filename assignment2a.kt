// Using if statements or when statement, create a program tofind if given year is leap or not

fun main() {
    val year=2024

    if (year%4==0){
        println("$year is a leap year")
    }
    else{
        println("$year is Not leap year")
    }
    
    val result=when(year%4){
        0->"$year is a leap year"
        else->"$year is not a leap year"
    }
    println(result)
}

