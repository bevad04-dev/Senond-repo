import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static double sum(Double[] array) {
       double sum = 0;
       for(int i = 0; i < array.length; i++){
           sum+=array[i];
       }
        System.out.println("Sum is this much "+sum);

        return sum;

    }

    public static double average(Double[] array) {
        double sum = sum(array);
       double average = sum/array.length;
       System.out.println("Average is "+average);
       return average;
    }

    public static double mode(Double[] array) {
        if(array.length==0|| array==null){
            throw new IllegalArgumentException("array can't be 0 or null");
        }
        Map<Double,Double> map = new HashMap<Double,Double>();
        for(Double num:array){
           map.put(num, map.getOrDefault((Object) num, (double) 0) + 1);
        }

        System.out.println("Mode is: "+map);
        return -1;
    }


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array");
        int n = input.nextInt();
        Double[] arraye = new Double[n];
        for(int i = 0; i < n; i++){
            arraye[i] = input.nextDouble();
        }

        for(double values:arraye){
            System.out.print(values+" ");

        }
        sum(arraye);

        average(arraye);

        mode(arraye);

    }

}
