package com.philosophy;

public class Filosofo extends Thread {

    private Forchette f;

    public Filosofo(Forchette f , String name){
        super(name);
        this.f = f;
    
    }

    public Forchette getF() {
        return f;
    }

    public void setF(Forchette f) {
        this.f = f;
    }

    public void pensa(){
         String name = Thread.currentThread().getName();
         
        try{
            System.out.println(name + "Sta pensando");
            
          Thread.sleep(2000); 
              

        }catch(IncompatibleClassChangeError e){
            e.printStackTrace();

        }

    }

     public void mangia(){
         String name = Thread.currentThread().getName();
         
        try{
            System.out.println(name + "Vuole Mangiare");
            f.prelevaForchette();
             Thread.sleep(4000); 
             f.rilasciaForchette();
              

        }catch(IncompatibleClassChangeError e){
            e.printStackTrace();

        }

    }

    public void run(){
        while (true) {
            pensa();
            mangia();
        }
    }

}
