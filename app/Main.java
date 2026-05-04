package app;
import java.util.Random;
import sort.*;
class Main{
    public static void main(String[] args){
        int original[] = new int[10_000];
        Random r = new Random();
        for (int i = 0; i < original.length; i++) {
            
            original[i] = r.nextInt();
        }
        int work[] = new int[original.length];
        int runs = 1000;

        SelectionSort sorter = new SelectionSort();

        long startTime = System.nanoTime();
        for(int i=0;i<runs;i++){
        System.arraycopy(original, 0, work, 0, original.length);
        sorter.run(work);

        }
        long endTime = System.nanoTime();

        System.out.println("Total Time for Selection Sort (in ns): " + (endTime-startTime));
        System.out.println("Sorted array(Selection Sort):");

        BubbleSort sorts = new BubbleSort();
        startTime = System.nanoTime();
        for(int i=0;i<runs;i++){
        System.arraycopy(original, 0, work, 0, original.length);
        sorts.sort(work);
        }
        endTime = System.nanoTime();
        System.out.println("Total Time for Bubble Sort (in ns): " + (endTime-startTime));
        System.out.println("Sorted array (Bubble Sort):");
        // BinarySearch bs = new BinarySearch();
        // int array [] = { 1,2,3,4,5,6,7,8,9,10};
        // bs.search(array,99);

        Merge_Sort ms = new Merge_Sort();
        startTime = System.nanoTime();
        for(int i=0;i<runs;i++){
        System.arraycopy(original, 0, work, 0, original.length);
            ms.mergeSort(work, 0, work.length-1);
        }
        endTime = System.nanoTime();
        System.out.println("Total Time for Merge Sort (in ns): " + (endTime-startTime));
        System.out.println("Sorted array (Merge Sort):");

        
    }
}