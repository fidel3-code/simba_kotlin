fun main() {

    val marks:Int=150

    if (marks>0 && marks<=30){
        println("You have failed")
    }
    else if(marks>30 && marks<=50){
        println("Average")
    }

    else if(marks>50 && marks<=70){
        println("Above Average")
    }

     else if(marks>70 && marks<=100){
        println("You have passed")
    }

    else{
        println("Invalid marks")
    }
}