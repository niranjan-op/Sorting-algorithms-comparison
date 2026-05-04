package sort;
public class SelectionSort {
    public void  run(int array[]){
        int beg = 0, end = array.length;
        while(beg<end){
            int min_ind = min(array,beg,end);
            swap(array, min_ind,beg);
            beg++;
        }
    }
    void swap (int array[], int i, int j){
        // array[i]= array[i]+ array[j];
        // array[j] = array[i]- array[j];
        // array[i] = array[i] - array[j];
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
    int min(int array[], int start, int end){
        int min=Integer.MAX_VALUE, min_ind=-1;
        for(int i=start;i<end;i++){
            if(min>array[i]){
                min = array[i];
                min_ind=i;
            }
        }
        return min_ind;
    }
}