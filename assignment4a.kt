fun main(){

    letters()
    num(no=10)
}

fun letters(){
    for(letters in 'A'..'Z')
    println(letters)
}




fun num(no:Int){

    

    if(no%3==0 && no%5==0){
        println("FizzBuzz")
    }

    else if(no%3==0){
        println("Fizz")

    }
    

    else if(no%5==0){
        println("Buzz")

    }
    


    else{
         println("Invalid Number")
    }
   

}