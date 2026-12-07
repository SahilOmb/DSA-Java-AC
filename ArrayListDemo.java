import java.util.*;
public class ArrayListDemo {
   public static void main(String[] args) {
     ArrayList<Integer> al = new ArrayList<>();
     al.add(1);
     al.add(2);
     al.add(3);
     al.add(4);

     System.out.println(al);
     System.out.println(al.get(2));
  
    al.remove(2);
    System.out.println(al);
    al.set(2,5);
    System.out.println(al);
    System.out.println(al.contains(5));
    System.out.println(al.size());

    for (int idx = 0; idx < al.size(); idx++) {
        if (al.get(idx)%2!=0){
            System.out.print(al.get(idx));
        }
   
    }
     System.out.println("");
/* 
for (int idx = al.size()-1; idx >= 0 ; idx--) {
    System.out.print(al.get(idx));
}
*/

    int left = 0, right = al.size()-1;
    while (left<=right){
        int temp = al.get(left);
        al.set(left, al.get(right));
        al.set(right,temp);

        left++;
        right--;
    }
    System.out.print(al);

   }
}
