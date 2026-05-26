package com.philosophy;

public class Forchette {
    private int nF;

    public Forchette(int nF){
     this.nF = nF;
    }
    public int getnF(){
        return nF;
    }
    public void setnF(int nF){
        this.nF = nF;
    }

    public synchronized void prelevaForchette(){
        String name = Thread.currentThread().getName();
        while(nF < 2){
            try{
                System.out.println( "Devi aspettare");
                wait();

            } catch(InterruptedException e){
                e.printStackTrace();
 
            }
        }
        System.out.println( name + "Inizia a mangiare");
        this.nF = -2;
    } 
    
    public synchronized void rilasciaForchette(){
        String name = Thread.currentThread().getName();
 
         System.out.println( name + "Smette di mangiare\n");

         this.nF = -2;
 //risvegia threrad filosofi dall'attesa.
         notifyAll();

  }
}


