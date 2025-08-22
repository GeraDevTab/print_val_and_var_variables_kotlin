fun main(){
    val language = "Kotlin"
    println(language) // prints "Kotlin" without quotes
    /*
    language = "java"
    println(language)
    //lanza un error al querer reasignar un valor
     */

    var dayOfWeek = "Monday"
    println(dayOfWeek) //prints Monday

    dayOfWeek = "Tuesday"
    println(dayOfWeek) // prints Tuesday

    //initializing a variable with the value of another variable
    val cost = 3
    val costOfCoffee = cost
    println(costOfCoffee)

    //storing different types of values
    val ten = 10
    val greeting = "Hello"
    val firstLetter = 'A'

    println(ten) //prints 10
    println(greeting) //prints hello
    println(firstLetter) //prints A

    /*
    restriction for mutable variables
    (when reassigning their values,
    you can only use new values of the same type
     as the initial one.
     */
    var number = 10
    println(number)
    number = 11 //ok
    println(number)
    //number = "twelve" //<-- al intentar asignar este valor, lanza error
    //println(number)

}
