package org.heidi;

public class serieCruzada {
    public static void main(String[] args){
        int i=1, j =10;
        for(i=1; i<=5;i++){
            if(i<5){
                System.out.print(i+ ",");
                System.out.print(j+ ",");
            }else{
                System.out.print(i+",");
                System.out.print(j);
            }
            j--;
        }
        i=1;
        j=10;
        System.out.println("");
        System.out.println("Serie con while");
        while(i<=5){
            if(i<5){
                System.out.print(i +",");
                System.out.print(j +",");
            }else{
                System.out.print(i +",");
                System.out.print(j);
            }
            i++;
            j--;
        }
        i=1;
        j=10;
        System.out.println("");
        System.out.println("Serie con Do while");
        do{
            if(i<5){
                System.out.print(i+",");
                System.out.print(j+",");
            }else{
                System.out.print(i+",");
                System.out.print(j);
            }
            i++;
            j--;
        }while(i<=5);
    }
}
