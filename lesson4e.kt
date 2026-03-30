fun main() {

    // A function that takes in letter n and prints all the numbers from n downwards using a while loop
    
    letter(10)

    println("...........")

    letter2(10)
    
}

fun letter(n: Int) {

    var n = 10
    while (n >= 0) {
        println("The value of n is $n")
        n--
    }
}



// A function that takes in letter n and prints all the numbers from n downwards using a for loop

fun letter2(n: Int) {

    for (n in 10 downTo 0) {
        println("The value of n is $n")
    }
}