public class InsertionSort{
    public static void main (String[] args){
        int[] griddy = {9,3,1,6,4};
        griddy = sort(griddy);
        for(int j = 0; j < griddy.length; j++){
            System.out.print(griddy[j]); 
        }
    }

    public static int[] sort(int[] griddy){
        for(int i = 1; i < griddy.length; i++){
            for(int n = i; n > 0; n--){
                if(griddy[n] < griddy[n - 1]){
                    int temp = griddy[n];
                    griddy[n] = griddy[n - 1];
                    griddy[n - 1] = temp;
                }
            }
        }
        return griddy;
    }
}

