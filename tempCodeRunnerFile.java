// public class Main {
    
// }
// Online Java Compiler
// Use this editor to write, compile and run your Java code online


// Write a program to find out the duplicate number of letters from the string and the count of that
// input - hello word
class Main {
    public static void main(String[] args) {
        System.out.println("Try programiz.pro");
        String s = "hello word";
        int count=0;
        String s2="";
        for( int i=0; i<s.length(); i++){
            for(int j=i+1; j<s.length(); j++){
               if( s.charAt(i)==s.charAt(j) ){
                    count++;
                    System.out.println(s.charAt(i));
               }
                
            }
        }
        System.out.println(count);
        
        
        
        // l=[1] mut orde
        // t=(1,) imut orde
        // def myfunc():
        // def __init__(self, a,b):
        //     self.A=a
        //     self.B=b
    }
}