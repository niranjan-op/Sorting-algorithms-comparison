
public class Main
{
    public static int[] merge(int[] left, int[] right){
        int i=0,j=0,smaller = 0,k=0;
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
public static void main(String[] args) {
    int[] src = {1,6,3,2,7,9,0,4,8,5};

    int[] firstBit  = merge(new int[]{src[0]}, new int[]{src[1]});
    int[] secondBit = merge(new int[]{src[2]}, new int[]{src[3]});
    int[] thirdBit  = merge(new int[]{src[4]}, new int[]{src[5]});
    int[] fourthBit = merge(new int[]{src[6]}, new int[]{src[7]});
    int[] fifthBit  = merge(new int[]{src[8]}, new int[]{src[9]});

    int[] firstAndSecond  = merge(firstBit, secondBit);
    int[] thirdAndFourth  = merge(thirdBit, fourthBit);

    int[] firstThroughFourth = merge(firstAndSecond, thirdAndFourth);

    int[] sortedList = merge(firstThroughFourth, fifthBit);

    for (int a : sortedList) {
        System.out.println(a);
    }
}

}