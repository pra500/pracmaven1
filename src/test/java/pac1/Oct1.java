package pac1;

//import java.util.HashSet;
import java.util.*;

public class Oct1 {

    public static void main(String[] args) {

//remove duplicates from an array


        

        int[] arr={1, 7, 7, 8, 8, 9};

        Set<Integer> set1=new TreeSet<Integer>();
        Set<Integer> set2=new TreeSet<Integer>();



        for(int i=0;i<=arr.length-1;i++)
        {

            /*
            if(!set1.add(arr[i]))  //7, 8
            {
                set2.add(arr[i]);

            }
*/



            if(set1.add(arr[i]))
            {
                set2.add(arr[i]);  //1, 7, 8, 9

            }


        }



    Iterator<Integer>se222=set2.iterator();

        while(se222.hasNext())
        {

            System.out.println(se222.next());
            //se222.next();
        }


//List<Integer>list1=new ArrayList<Integer>(se222);



//convert list to set set to list












        //remove duplicates in an array and then sort it in ascending order





//**********

/*
        Set<Integer> set=new HashSet<Integer>();

        set.add(12);
        set.add(22);
        set.add(3);

        List<Integer>list=new ArrayList<Integer>(set);

        Collections.sort(list, Collections.reverseOrder());  //[22, 12, 3]
       // Collections.reverseOrder();

        System.out.println(list);
*/




        //list to set:

            List<Integer> list1=new ArrayList<Integer>();
            list1.add(9);
            list1.add(90);
            list1.add(19);
            list1.add(19);

            Set<Integer>sett=new HashSet<Integer>(list1);

        /*
        Iterator<Integer>itr=sett.iterator();
        while(itr.hasNext())
        {
            System.out.println("*******" + itr.next());
        }
*/

        for(int i:sett)
        {

            System.out.println(i);
        }


        System.out.println("-----");

        List<Integer> list21=new ArrayList<Integer>();
        list21.add(9);
        list21.add(78);
        list21.add(7);
        list21.add(7);


/*

        Set<Integer> set5=new TreeSet<Integer>(list21);

        for(int i:set5)
        {
            System.out.println(i);
        }

*/




        Set<Integer> set5=new LinkedHashSet<>(list21);

        for(int i:set5)
        {
            System.out.println(i);
        }










        //
















































    }
}

