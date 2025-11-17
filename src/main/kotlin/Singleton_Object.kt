

/*
WHY WE USE INSTANCE??  TO CALL SOME PROPERTIES OF SOME CLASS IN OUR CLASS
class Car {
    fun drive() {
        println("Driving...")
    }
}

val myCar = Car()   // <- THIS IS AN INSTANCE
myCar.drive()      // <- THIS IS OBJECT

SO WE CAN ACCESS THE PROPERTIES OF THE CAR CLASS

THE SINGLETON OBJECT IS A OBJECT IN WHICH WE CREATE A SINGLE INSTANCE
IF WE HAVE SOME SCENARIO IN WE WANT A INSTANCE IT WILL ONLY CREATE A SINGLE INSTANCE
why we use private constructor, BECAUSE WE WANT THAT SOMEONE IS GOT OUR DATABASE OR WE WANT TO HIDE THESE DETAILS FROM THE USER
WE USE COMPANION OBJECT FOR TO ACCESS THIS INSTANCE TO SOMEWHERE ELSE

FIRST WE HAVE TO CREATE A PRIVATE VARIABLE AS A NULLABLE INSTANCE
THEN WE CREATE A FUNCTION IN WE CHECK FOR THE INSTANCE THAT IS NULL OR NOT IF NULL THEN INSTANCE GOT THE DATABASE
output ;_ Database@1f32e575

WHAT IF WE GOT MULTIPLE THREADS ARE TRYING TO ACCESS OUT INSTANCE
;- IN THIS CASE OUR CODE WILL BE CREATED DUPLICATE OBJECTS, IN THIS CAS WE USE SYNCHRONIZED KEYWORD synchronized(this)
SO NOW THIS IS THREAD SAFE
AND ALSO WE CALL IN OTHER CLASS OR FUNCTION AS Database() / Database.invoke()

ONCE THE INSTANCE IS CREATE IT GIVE SAME INSTANCE OBJECT

THERE ARE ONE MORE KOTLIN PATTERN WHICH RESOLVE THIS, SO WE DON'T HAVE TO THAT MANY LINE FOR INSTANCE
WE USE DIRECT OBJECT FOR OUR SINGLETON OBJECT
BELOW IS EX..
IN OBJECT WE JUST INITIALIZE THIS IN THIS ALSO WE CREATE A SINGLETON INSTANCE

NOTE : SINGLETON OBJECT LIKE CREATING FOR SOME SPECIAL CASES INSTANCE

// ----------------OLD ONE-----------------------
//class Database private constructor(){
//
//    companion object{
//
//        private var instance : Database? = null
//
//        operator fun invoke() = synchronized(this) {
//            if(instance == null)
//                instance = Database()
//
//           instance
//        }
//    }
//
//}



*/


// -----------------UPGARDE-----------------------
object Singleton{
    init {
         println("Singleton init")
    }

}


fun main(){


    println(Singleton)
    println(Singleton)


//    println(Database())
//    println(Database.invoke())

}

