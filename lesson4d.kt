fun main() {

    add(num1=6,num2=7)
    subtract(num1=45,num2=15)
    multiply(num1=60,num2=360)
    divide(num1=360,num2=3)
    modulus(num1=17,num2=4)
    simpleInterest(principle=45000,rate=12,time=6)
    bodyMaxIndex(weight=72,height=6)

    
    
}

// A function with parameters to add two numbers
fun add(num1:Int,num2:Int){

    val sum=num1+num2
    println("The sum is $sum")

}

// A function with parameters to subtract two numbers
fun subtract(num1:Int,num2:Int){

    val difference=num1-num2
    println("The difference is $difference")

}

// A function with parameters to multiply two numbers
fun multiply(num1:Int,num2:Int){

    val product=num1*num2
    println("The product is $product")

}

// A function with parameters to divide two numbers
fun divide(num1:Int,num2:Int){

    val quotient=num1/num2
    println("The quotient is $quotient")

}

// A function with parameters to get the modulus of two numbers
fun modulus(num1:Int,num2:Int){

    val remainder=num1%num2
    println("The remainder is $remainder")

}

// A function with parameters to get simpleinterest
fun simpleInterest(principle:Int,rate:Int,time:Int){

    var simpleInterest=principle*rate*time/100
    println("The simple interest is $simpleInterest")

}

// A function with parameters to get bodyMaxIndex
fun bodyMaxIndex(weight:Int,height:Int){

    var bmi=weight/(height*height)
    println("The Body Max Index is $bmi")

}