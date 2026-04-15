/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.activity3;

/**
 *
 * @author kobus
 */
// ====================| Vehicle interface
interface Vehicle {
    void start();
}

// ====================| Engine class
class Engine {
    private String type;
    
    // Constructor
    public Engine (String type) {
        this.type = type;
    }
    
    // Start
    public void Start(){
        System.out.println("Engine is starting...");
    }
}
// ====================| Car class - has an engine (Composition)
class Car implements Vehicle{
    final Engine engine;
    
    // Constructor
    public Car (String engineType){
        this.engine = new Engine(engineType);
    }
    
    // Start the car
    @Override
    public void start(){
        System.out.println("Starting car");
        engine.Start();
    }
}

// ====================| Truck class - Extends car
class Truck extends Car {
    public Truck (String engineType){
        super(engineType);
    }
    
    // Start the Truck
    @Override
    public void start(){
        System.out.println("Starting truck");
        engine.Start();
    }
}

// ====================| Main class
public class Activity3 {

    public static void main(String[] args) {
        Vehicle car1 = new Car("500v5");
        Vehicle truck1 = new Truck("700v8");
        car1.start();
        truck1.start();
    }
}
