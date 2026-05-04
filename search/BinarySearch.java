package search;

public class BinarySearch{
    public int search(int[] array, int key){
        int value = RecursiveSearch(0, array.length-1, array, key);
        if(value!=-1){
            System.out.println("Found at:"+value);
        }
        else{
            System.out.println("Not Found!");
        }
        return 0;
    }
    int IterativeSearch(int[] array, int key){
        int start = 0, end = array.length-1;
        while(start<=end){
            int mid = (start + end)/2;
            if(array[mid]==key){
                return mid;
            }
            else if( array[mid]<key){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return -1;
    }

    int RecursiveSearch(int start, int end, int[] array, int key){
        int mid = (start + end)/2;
        if(start>=end){
            return -1;
        }
        if(array[mid]==key){
            return mid;
        }
        else if (array[mid]>key){
            return RecursiveSearch(start, mid-1, array, key);
        }
        else if (array[mid]<key){
            return RecursiveSearch(mid+1, end, array, key);
        // }
        // else {
        //     return -1;
        }
        return -1;
    }
}