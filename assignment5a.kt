fun main() {

    var employeeObject=Employee()
    employeeObject.manage()
    employeeObject.task()
    
}

open class Manager{
    fun manage(){
        println("The manager can manage")
    }
}

class Employee:Manager(){
    fun task(){
        println("The employee can perform tasks")
    }
}