import java.util.*;   // Import Collection Framework

public class List_ArrayList {

    public static void main(String[] args) {

        /* ======================================================
           1 What is List?
           ------------------------------------------------------
           - List is an INTERFACE in Java
           - It belongs to java.util package
           - It allows:
             ✔ Ordered elements
             ✔ Duplicate values
             ✔ Index-based access
           - List cannot be instantiated directly
           ====================================================== */

        // List<Integer> list = new List<>(); ❌ INVALID
        List<Integer> list = new ArrayList<>(); // ✅ VALID


        /* ======================================================
           2️⃣ What is ArrayList?
           ------------------------------------------------------
           - ArrayList is a CLASS
           - It implements List interface
           - Internally uses a DYNAMIC ARRAY
           - Size grows automatically
           ====================================================== */


        /* ======================================================
           3️⃣ Adding elements to ArrayList
           ------------------------------------------------------
           add(element)
           add(index, element)
           ====================================================== */

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(20);   // Duplicates allowed
        list.add(40);

        list.add(2, 99); // Insert at index 2

        System.out.println("After adding elements:");
        System.out.println(list);


        /* ======================================================
           4️⃣ Accessing elements
           ------------------------------------------------------
           - get(index)
           ====================================================== */

        System.out.println("\nElement at index 2: " + list.get(2));


        /* ======================================================
           5️⃣ Updating elements
           ------------------------------------------------------
           - set(index, newValue)
           ====================================================== */

        list.set(1, 55);
        System.out.println("\nAfter updating index 1:");
        System.out.println(list);


        /* ======================================================
           6️⃣ Removing elements
           ------------------------------------------------------
           remove(index)
           remove(Object)
           ====================================================== */

        list.remove(3);          // Removes element at index 3
        list.remove(Integer.valueOf(20)); // Removes first occurrence of 20

        System.out.println("\nAfter removing elements:");
        System.out.println(list);


        /* ======================================================
           7️⃣ Size of ArrayList
           ------------------------------------------------------
           size()
           ====================================================== */

        System.out.println("\nSize of list: " + list.size());


        /* ======================================================
           8️⃣ Checking element existence
           ------------------------------------------------------
           contains(element)
           ====================================================== */

        System.out.println("\nContains 30? " + list.contains(30));
        System.out.println("Contains 100? " + list.contains(100));


        /* ======================================================
           9️⃣ Iterating over ArrayList
           ====================================================== */

        System.out.println("\nUsing for loop:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }

        System.out.println("\nUsing enhanced for loop:");
        for (Integer x : list) {
            System.out.println(x);
        }

        System.out.println("\nUsing Iterator:");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }


        /* ======================================================
           🔟 Sorting ArrayList
           ------------------------------------------------------
           Collections.sort()
           ====================================================== */

        Collections.sort(list);
        System.out.println("\nAfter sorting:");
        System.out.println(list);


        /* ======================================================
           1️⃣1️⃣ Converting Array → ArrayList
           ====================================================== */

        int[] arr = {5, 2, 8, 1};

        List<Integer> list2 = new ArrayList<>();
        for (int x : arr) {
            list2.add(x);
        }

        System.out.println("\nArray converted to ArrayList:");
        System.out.println(list2);


        /* ======================================================
           1️⃣2️⃣ Converting ArrayList → Array
           ====================================================== */

        Integer[] newArr = list.toArray(new Integer[0]);

        System.out.println("\nArray converted from ArrayList:");
        for (int x : newArr) {
            System.out.println(x);
        }


        /* ======================================================
           1️⃣3️⃣ Clearing ArrayList
           ====================================================== */

        list.clear();
        System.out.println("\nAfter clearing list:");
        System.out.println(list);
    }
}
