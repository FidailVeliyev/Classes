//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

    class Person {
        var name: String
        var age : Int
        var height : Double
    }

    class Person {
        var name: String = "Abid"
        var age : Int = 40
        var height : Double = 6.0
    }

    fun main(args: Array<String>) {
        val person = Person()
        println("Name ${person.name}, Age ${person.age} Height${person.height}")
    }

    public class Person {
        String name;
        int age;
        double height;
        Person(String n, int a, double h){
            name = n;
            age = a;
            height = h;
        }
        public double getHeight() {
            return height;
        }
        public void setHeight(double height) {
            this.height = height;
        }
        public int getAge() {
            return age;
        }
        public void setAge(int age) {
            this.age = age;
        }
        public String getName() {
            return name;
        }
        public void setName(String name) {
            this.name = name;
        }
    }

    class Person (val name: String, var age: Int, var height : Double)
    fun main(args: Array<String>) {
        val person = Person("Abid", 40, 5.10)
        val value = person.name
        person.height = 6.0
        println("name ${person.name}, age ${person.age}, height
        {person.height}")
    }

    un main(args: Array<String>) {
        val p1 = Person()
        println("Name ${p1.name}, Age ${p1.age} Height ${p1.height}")

        val p2 = Person()
        println("Name ${p2.name}, Age ${p2.age} Height ${p2.height}")

        p2.name = "Khan"
        p2.age = 31

        println("Name ${p2.name}, Age ${p2.age} Height ${p2.height}")
    }

    class Person constructor(val name: String, var age: Int, var height :
    Double)
    fun main(args: Array<String>) {
        val p1 = Person("Abid", 40, 6.0)
        println("Name ${p1.name}, Age ${p1.age} Height ${p1.height}")
        val p2 = Person("Igor", 35, 6.0)
        println("Name ${p2.name}, Age ${p2.age} Height ${p2.height}")
    }

    class Person (pName: String, pAge: Int, pHeight: Double) {
        val name: String = pName
        var age: Int = pAge
        var height : Double = pHeight
    }
    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        println("Name ${abid.name}, Age ${abid.age} Height ${abid.height}")
    }

    class Person(pName: String, pAge: Int, pHeight : Double ) {
        var name : String
        var age : Int
        var height : Double
        init {
            name = pName
            age = pAge
            height = pHeight
        }
    }
    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        println("Name ${abid.name}, Age ${abid.age} Height ${abid.height}")
    }

    class Person(pName: String, pAge: Int, pHeight : Double ) {
        var name : String
        var age : Int
        var height : Double
        init {
            name = pName
            age = pAge
            height = pHeight
            require(name.trim().isNotEmpty()) {"Name should not empty"}
            require(age > 0 ) {"Age is not correct"}
            require(height > 0) {"Height is not correct"}
        }
    }

    fun main(args: Array<String>) {
        val abid = Person("Abid", 0, 0.0)
        println("Name ${abid.name}, Age ${abid.age} Height ${abid.height}")
    }

    class Person(name: String, age: Int, height : Double ) {
        var name : String
        var age : Int
        var height : Double
        init {
            this.name = name
            this.age = age
            this.height = height
        }
    }
    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        println("Name ${abid.name}, Age ${abid.age} Height ${abid.height}")
    }

    class Person(name: String, age: Int) {
        var name : String
        var age : Int
        var height : Double
        init {
            this.name = name
            this.age = age
            this.height = 0.0
        }
        constructor(name: String, age: Int, height: Double) : this(name, age) {
            this.height = height
        }
    }

    fun main(args: Array<String>) {
        val abid = Person("Abid", 40)
        println("Name ${abid.name}, Age ${abid.age}")
        val igor = Person("Igor", 35, 6.0)
        println("Name ${igor.name}, Age ${igor.age} Height ${igor.height}")
    }

    class Product(name: String, category: String)
    init {
        this.name = name
        this.category = category
        this.price = 0.0
        this.quantity = 0
    }

    constructor(name: String, category: String, price: Double) : this(name,
    category){
        this.price = price
        this.quantity = quantity
    }

    class Product(name: String, category: String) {
        val name: String
        val category: String
        var price : Double
        var quantity : Int
        init {
            this.name = name
            this.category = category
            this.price = 0.0
            this.quantity = 0
        }
        constructor(name: String, category: String, price: Double) : this(name,
            category){
            this.price = price
        }
        constructor(name: String, category: String, price: Double, quantity: Int)
                : this(name, category, price){
            this.quantity = quantity
        }
    }
    fun main(args: Array<String>) {
        val audioPlayer = Product("MP3 Player","Electronics")
        println("Product name = ${audioPlayer.name}, Category =
            ${audioPlayer.category}, Price = ${audioPlayer.price}$ and Available
        Quantity = ${audioPlayer.quantity}")
        val flashRam = Product("Flash Ram","Electronics", 35.0)
        println("Product name = ${flashRam.name}, Category = ${flashRam.category},
                Price = ${flashRam.price}$ and Available Quantity =
        ${audioPlayer.quantity}")
        val toy = Product("Teddy Bear","Toy", 10.0, 54)
        println("Product name = ${toy.name}, Category = ${toy.category}, Price =
            ${toy.price}$ and Available Quantity = ${toy.quantity}")
    }

    class Person(val name: String, var age: Int = 0, var height : Double = 0.0
    )
    fun main(args: Array<String>) {
        val jon = Person("Jon")
        println("name ${jon.name}, age ${jon.age}, height ${jon.height}")
        val abid = Person("Abid", 40)
        println("name ${abid.name}, age ${abid.age}, height ${abid.height}")
        val igor = Person("Igor", 35, 6.0)
        println("name ${igor.name}, age ${igor.age}, height ${igor.height}")
    }

    class Person(val name: String, var age: Int = 0, var height : Double = 0.0,
                 var weight : Double = 0.0)
    fun main(args: Array<String>) {
        val ali = Person(name = "Ali", age = 34, height = 6.1, weight = 78.5)
        println("name ${ali.name}, age ${ali.age}, height ${ali.height}, weight
            ${ali.weight}")
    }

    class Person(val name: String, var age: Int = 0, var height : Double = 0.0,
                 var weight : Double = 0.0)
    fun main(args: Array<String>) {
        val ali = Person(name = "Ali", age = 34, height = 6.1, weight = 78.5)
        println("name ${ali.name}, age ${ali.age}, height ${ali.height}, weight
            ${ali.weight}")
        val bob = Person(weight = 73.5, age = 37, name = "Bob", height = 5.8)
        println("name ${bob.name}, age ${bob.age}, height ${bob.height}, weight
            ${bob.weight}")
    }

    ClassName (property=value)
    fun main(args: Array<String>) {
        val person = Person("Abid", 40, 6.0)
        println("Name ${person.name}, Age ${person.age} Height
            ${person.height}")
        println(person.toString())
    }

    class Person(var name : String, var age : Int, var height : Double)
    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        val khan = Person("Abid", 40, 6.0)
        if(abid == khan) {
            println("Both Persons are same")
        } else {
            println("Different persons")
        }
    }

    class Person(var name : String, var age: Int, var height: Double)
    fun main(args: Array<String>) {
        val p1 = Person("Abid", 40, 6.0)
        val p2 = Person("Abid", 40, 6.0)
        val p3 = Person("Khan", 40, 6.0)
        val set = hashSetOf(p1,p2,p3)
        println("Set contains ${set.size} elements")
        val result = set.contains(Person("Abid",40,6.0))
        println("Search result = $result")
    }

    class Person (val name: String, var age : Int , var height :
    Double) {
        fun speak() {
            println("My name is $name , i am $age years old and I am
                $height feet tall")
        }
    }
    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        abid.speak()
    }

    class Person (val name: String, var age : Int , var height :
    Double){
        fun speak(){
            println("My name is $name , i am $age years old and I am
                $height feet tall")
        }
        fun sleep(){
            println("Zzzzzzz....")
        }
        fun eat(){
            println("I am eating a delicious vegetarian dish")
        }
    }

    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        abid.speak()
        abid.eat()
        abid.sleep()

    }

    class Person (val name: String, var age : Int , var height : Double){
        fun info() : String {
            return "My name is $name , i am $age years old and
            I am $height feet tall"
        }
        fun greet(message : String){
            println("Hi I am $name.... $message")
        }
    }
    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        abid.greet("Nice to meet you!!!")
        val text = abid.info()
        println(text)
    }

    class Person (val name: String, var age : Int , var height : Double){
        fun speak(){
            println("My name is $name , i am $age years old and
                    I am $height feet tall")
        }
        fun greet(message : String){
            println("Hi I am $name.... $message")
        }
        fun greet(){
            println("Hi I am $name.... Nice to meet you!!!")
        }
    }
    fun main(args: Array<String>) {
        val abid = Person("Abid", 40, 6.0)
        abid.greet()
        abid.greet("How are you doing, it is a pleasure to have you here:")
    }

    class Calculator{
        fun add(v1 : Int, v2 : Int) = v1 + v2
        fun add(v1 : Double, v2 : Double) = v1 + v2
        fun add(v1 : Float, v2 : Float) = v1 + v2
        fun add(v1 : Int, v2 : Int, v3 : Int) = v1 + v2 + v3
        fun max(v1 : Int, v2 : Int) = if (v1 >= v2) {
            v1
        } else {
            v2
        }
        fun max(v1 : Double, v2 : Double) = if (v1 >= v2) {
            v1
        } else {
            v2
        }
    }
    fun main(args: Array<String>) {
        val calc = Calculator()
        println(calc.add(2,2))
        println(calc.add(3.0,3.0))
        println(calc.add(4.0f,4.0f))
        println("MAX "+ calc.max(3,4))
    }

    fun add(v1 : Int, v2 : Int) : Int {
        return v1 + v2
    }
    fun add(v1 : Int, v2 : Int) : Double {
        return v1.toDouble() + v2.toDouble()
    }


}