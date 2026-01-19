
public class MergeSort{
    public static void main(String[] args){
        int[] arr = {5,3,6,9,1};
        Merge(arr);
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
        }
    }

    public static void Merge(int [] tsundere){
        if(tsundere.length <= 1){
            return;
        }

        int mid = tsundere.length/2;

        int l = mid;
        int r = tsundere.length - mid;
    
        int[] left = new int[l];
        int[] right = new int[r];

        for(int i = 0; i < l; i++){
            left[i] = tsundere[i];
        }
        for(int n = 0; n < r; n++){
            right[n] = tsundere[n + mid];
        }

        Merge(right); //IM OVERFLOWING!!!!!!!!
        Merge(left);

        int lft = 0;
        int rit = 0;
        int p = 0;//the index
        while(lft < left.length && rit < right.length){
            if(left[lft] < right[rit]){
                tsundere[p] = left[lft];
                lft++;
            }else if(right[rit] < left[lft]){
                tsundere[p] = right[rit];
                rit++;
            }
            p++;
        }

        while(lft < left.length){
            tsundere[p] = left[lft];
            lft++;
            p++;
        }

        while(rit < right.length){
            tsundere[p] = right[rit];
            rit++;
            p++;
        }

    }
}
