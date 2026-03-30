fun main(){

    add()
    subtract()
    multiply()
    divide()
    modulus()
    simpleInterest()
    bodyMaxIndex()

}

fun add(){
    var num1=2
    var num2=3
    var sum=num1+num2

    println("The sum is $sum")
}

fun subtract(){
    var num1=10
    var num2=6
    var difference=num1-num2

    println("The difference is $difference")
}

fun multiply(){
    var num1=10
    var num2=6
    var product=num1*num2

    println("The product is $product")
}

fun divide(){
    var num1=60
    var num2=6
    var quotient=num1/num2

    println("The quotient is $quotient")
}

fun modulus(){
    var num1=20
    var num2=6
    var remainder=num1%num2

    println("The remainder is $remainder")
}

fun simpleInterest(){
    var principle=67000
    var rate=12
    var time=5
    var simpleInterest=principle*rate*time/100

    println("The simple interest is $simpleInterest")
}

fun bodyMaxIndex(){
    var weight=76
    var height=6
    var bmi=weight/(height*height)

    println("The Body Max Index is $bmi")
}