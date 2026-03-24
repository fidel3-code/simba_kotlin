fun main(){
// Arithmetic Operators-addition,subtraction,multiplication,division,modulus

val num1=80
val num2=20
val principal=1000
val rate=5
val time=2
val height=5
val weight=70

val addition:Int=num1+num2
println("The sum is : $addition")
val subtraction:Int=num1-num2
println("The difference is : $subtraction")
val multiplication:Int=num1*num2
println("The product is : $multiplication")
val division:Int=num1/num2
println("The division is : $division")
val modulus:Int=num1%num2
println("The remainder is : $modulus")
val simpleInterest=principal*rate*time/100
println("The simple interest is : $simpleInterest")
val bmi=weight/(height*height)
println("The BMI is : $bmi")
}