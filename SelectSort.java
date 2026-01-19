
public class SelectSort{
    public static void main (String[] args){
        int[] griddy = {3,1,4,5,7,9};
        griddy = sort(griddy);
        for(int j = 0; j < griddy.length; j++){
            System.out.print(griddy[j]); 
        }
    }

    public static int[] sort(int[] griddy){
        int min = Integer.MAX_VALUE;
        int temp = 0;
        for(int i = 0; i < griddy.length; i++){
            min = griddy[i];
            for(int n = i + 1; n < griddy.length; n++){
                if(griddy[n] < min){
                    min = griddy[n];
                    temp = griddy[i];
                    griddy[i] = min;
                    griddy[n] = temp;
                }
            }

        }
        return griddy;
    }

}
