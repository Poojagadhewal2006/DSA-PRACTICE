// import java.util.*;
import java.util.ArrayList;
public class Arraylist {
    public static void main(String[] args) {
    ArrayList<Integer> list = new ArrayList<>();
    list.add(10);
    list.add(20);
    list.add(30);
    System.out.println(list);
    list.set(2,50);
    list.remove(1);
    System.out.println(list);
        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
    }
        for(int num:list){
            System.out.println(num);
        }
         //chect value is present or not
//        System.out.println(list.contains(89));
//         int max = list.get(0);
//         for(int num:list){
//             if(num>max){
//                 max=num;
//             }
//         }
//        System.out.println(max);
//         int sum=0;
//         for(int num:list){
//             sum+=num;
//         }
//        System.out.println(sum);
//         double avg=(double) sum/ list.size();
//        System.out.println(avg);
        //revese the list
//        for(int i= list.size()-1;i>=0;i--){
//            System.out.println(list.get(i));
//        }

//        int even=0;
//         int odd=0;
//         for(int i=0;i< list.size();i++){
//             if(list.get(i)%2==0){
//                 even++;
//             }else{
//                 odd++;
//             }
//         }
//         System.out.println(even);

//        Collections.sort(list,Collections.reverseOrder());
//        System.out.println(list);
        //Second largest
//          int largest=
//        for(int i=0;i< list.size();i++){
//        }

        //swap
//        int temp=list.get(0);
//        list.set(0,list.get(1));
//        list.set(1,temp);
//        System.out.println(list);

        //copy list
//        ArrayList<Integer>list2=new ArrayList<>(list);
//        System.out.println(list2);

        //merge two list
//        ArrayList<Integer>list3 = new ArrayList<>();
//        list3.add(100);
//        list3.add(200);
//        list3.add(100);
//        list3.addAll(list2);
//        list3.addAll(list);
//        System.out.println(list3);

        //duplicate
//        HashSet<Integer> set=new HashSet<>(list3);
//        System.out.println(set);

        //frequency count
//        int frecount=10;
//         int count=0;
//         for(int num:list3){
//            if(num==frecount){
//                count++;
//            }
//        }
//        System.out.println(count);



//         //2D Array
//         ArrayList<ArrayList<Integer>> matrix=new ArrayList<>();

//         ArrayList<Integer> row1 =new ArrayList<>();
//         row1.add(10);
//         row1.add(20);
//         row1.add(30);
//         ArrayList<Integer> row2 =new ArrayList<>();
//         row2.add(40);
//         row2.add(50);
//         row2.add(60);
//         ArrayList<Integer> row3 =new ArrayList<>();
//         row3.add(90);
//         row3.add(50);
//         row3.add(80);
//         matrix.add(row1);
//         matrix.add(row2);
//         matrix.add(row3);
//         System.out.println(matrix);

//         ArrayList<ArrayList<Integer>> matrix2=new ArrayList<>();
//         ArrayList<Integer> row21 =new ArrayList<>();
//         row21.add(14);
//         row21.add(26);
//         row21.add(36);
//         ArrayList<Integer> row22 =new ArrayList<>();
//         row22.add(48);
//         row22.add(53);
//         row22.add(65);
//         ArrayList<Integer> row32 =new ArrayList<>();
//         row32.add(90);
//         row32.add(55);
//         row32.add(80);
//         matrix2.add(row21);
//         matrix2.add(row22);
//         matrix2.add(row32);
//         System.out.println(matrix2);

//         //multipliction of two matrix

// //     new capacity=old capacity+old capacity/2;
    }
}