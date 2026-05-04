package sort;

public class Merge_Sort {
    public static int[] merge(int[] left, int[] right){
        int i=0,j=0,k=0;
        int[] temp = new int[left.length+right.length];
        while(i<left.length && j<right.length){
            if(left[i]<right[j]){
                temp[k]=left[i];
                k++;
                i++;
            }
            else{
                temp[k]= right[j];
                j++;
                k++;
            }
        }
        while(i<left.length){
            temp[k]= left[i];
            i++;
            k++;
        }
        while(j<right.length){
            temp[k]= right[j];
            j++;
            k++;
        }
        return temp;
    }
        public int[] mergeSort(int[]array, int left, int right){
        int mid = left + (right-left)/2;
        if(left>=right){
            return new int[]{array[left]};
        }
        int[] left_ = mergeSort(array,left,mid);
        int[] right_= mergeSort(array,mid+1, right);
        int temp[] = merge(left_, right_);
        return temp;
    }
    public int[] sort(int[] array){
        return mergeSort(array, 0, array.length-1);
    }
}