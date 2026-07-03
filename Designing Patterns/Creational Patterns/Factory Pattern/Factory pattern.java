// The Factory Method Pattern is a creational design pattern that provides an interface for creating objects in a superclass, but allows subclasses to alter the type of objects that will be created.

//Instead of calling a new operator directly to instantiate an object, you call a special "factory" method to do it for you.

//Imagine you are building a logistics management application. The first version of your app can only handle transportation by Trucks, so the bulk of your code lives inside the Truck class.

// <!-- Later, your app becomes popular, and you need to introduce Ships into the mix. If the rest of the code is already tightly coupled to the Truck class, adding Ship requires rewriting a massive chunk of the codebase.

// The Factory Method pattern solves this by suggesting that you replace direct object construction calls (using the new operator) with calls to a special factory method. -->


// <!-- Why Use It?
// Decoupling: It separates the product construction code from the code that actually uses the product.

// Single Responsibility Principle: You can move the product creation code into one place in the program, making the code easier to maintain.

// Open/Closed Principle: You can introduce new types of products into the program without breaking existing client code. -->

interface Transport{
    void send();
}
class Road implements Transport{
    @Override
    public void send(){
        System.out.println("send via road");
    }
}
class Sea implements Transport{
    @Override
    public void send(){
        System.out.println("send via sea");
    }
}
class Air implements Transport{
    @Override
    public void send(){
        System.out.println("send via air");
    }
}

//so later when we req via air we need not to break the existing logic 

class LogisticServices{
    public void send(String mode){
        if(mode=="Road"){
            Transport t=new Road();
            t.send();
        }
        else if(mode=="Sea"){
            Transport t=new Sea();
            t.send();
        }
        else if(mode=="Air"){
            Transport t=new Air();
            t.send();
        }// now suppose we want to add air also so there we need to change the primary code so voilation single responsibility principe
    }
}

//factory pattern
// use a factory method bcz we dont want the class to know that exactly which class is being instantiated. we just want to call the factory method and get the object of the class we want to use.

class LogisticsFactory{
    public static Transport getTransport(String mode){
        if(mode=="Road"){
            return new Road();  //so here we are returning the direct object of the class we want to use but the class which is calling this method does not know which class is being instantiated. it just knows that it is getting an object of type Transport
        }
        else if(mode=="Sea"){
            return new Sea();
        }
        else{
            throw new IllegalArgumentException("Invalid mode of transport");
        }
    }
}

class LogisticServicesFactory{
    public void send(String mode){
        Transport t=LogisticsFactory.getTransport(mode);  //so here it does not know which class is being instantiated it just knows that it is getting an object of type Transport and then it can call the send method on that object
        t.send();
    }
    
}

//helps in loose coupling //enhence extensibility // folowing srp and ocp principles //helps in code usebility ///
///cons are complexity increases //more classes are created //more code is written //more time is taken to write the code
/// 
/// 