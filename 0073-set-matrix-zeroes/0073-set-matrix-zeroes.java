class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        boolean arr[][]=new boolean[m][n];
       matrix[0][0]=matrix[0][0];
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(matrix[i][j]==0){
                    arr[i][j]=true;

                }
                
            }
        }
        int x=arr.length;
        int y=arr[0].length;
         for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                 if(arr[i][j]==true){
                   for(int k=0; k<y; k++){
                    matrix[i][k]=0;
                  }
                  for(int k=0; k<x; k++ ){
                   matrix[k][j]=0;
                }
            }
            }
         }

        // for(int j=0; j<n; j++){
        //     if(matrix[0][j]==0){
        //       for(int i=j; i<n; i++){
        //         matrix[0][i]=0;
        //       }
        //     }
        // }

        //     }
        //  }
        // int x=arr.length;
        // int y=arr[0].length;
       
        // if(arr[i][j]==true){
        //     for(int k=0; k<y; k++){
        //         matrix[i][k]=0;
        //     }
        //     for(int k=0; k<x; k++ ){
        //         matrix[k][j]=0;
        //     }
        // }

        // for(int j=0; j<n; j++){
        //     if(matrix[0][j]==0){
        //       for(int i=j; i<n; i++){
        //         matrix[0][i]=0;
        //       }
        //     }
        // }
    }
}