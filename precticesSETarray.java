public class precticesSETarray {
    public static void main(String[] args) {
        // float [] marks = {23.8f,34.3f,45.4f,56.7f,67.5f};
        // float sum = 0;
        // for(float element:marks){
        //     sum = sum + element;
        // }
        // System.out.println("The value of sum is : "+ sum);




        // float [] marks = {23.8f,34.3f,45.4f,56.7f,67.5f};
        // float num = 27.8f;
        // boolean isInArray = false;
        // for(float element:marks){
        //     if(num==element){
        //         isInArray = true;
        //         break;
        //     }
        // } 
        // if(isInArray){
        //     System.out.println("the value is present in the array : ");
        // }
        // else{
        //     System.out.println("the value of present in not array : ");
        // }




        // float [] marks = {23.8f,34.3f,45.4f,56.7f,67.5f};
        // float sum = 0;
        // for(float element:marks){
        //     sum = sum + element;
        // }
        // System.out.println("The value of average marks is : "+ sum/marks.length);






//         int [][] mat1 = {{1,2,3},
//                          {4,5,6}};
        
//         int [][] mat2 = {{2,6,13},
//                          {3,7,1}};
        
//          int [][] result = {{0,0,0},
//                             {0,0,0}};
//         for(int i=0; i<mat1.length; i++){
//             for(int j=0; j<mat1[i].length; j++){
//                 System.out.format("seting value for i=%d and j=%d\n", i,j);
//                 result[i][j]= mat1[i][j] + mat2[i][j];
//             }
//         }
// // printing the element of a 2-D Array
//         for(int i=0; i<mat1.length; i++){
//             for(int j=0; j<mat1[i].length; j++){
//                 System.out.print(result[i][j] + " ");
//                 result[i][j]= mat1[i][j] + mat2[i][j];
//             }
//             System.out.println(" ");
//         }







        // int [] arr = {1,2,3,4,5,6,45,23};
        // int l = arr.length;
        // int n = Math.floorDiv(l, 2);
        // int temp;
        // for(int i=0; i<n; i++){
        //     // System.out.println(i);
        //     temp = arr[i];
        //     arr[i] = arr[l-i-1];
        //     arr[l-i-1] = temp;
        // }
        // for(int element:arr){
        //     System.out.print(element +" " );
        // }





        
        // int [] arr = {1,2,3,4,5,6,45,23};
        // int max = Integer.MIN_VALUE;
        // for(int e:arr){
        //     if(e>max){
        //         max = e;

        //     }
        // }
        // System.out.println("the value of the maximum element in this array is :"+max);







        //  int [] arr = {16,22,31,94,58,6,45,23};
        // int min = Integer.MAX_VALUE;
        // for(int e:arr){
        //     if(e<min){
        //         min = e;

        //     }
        // }
        // System.out.println("the value of the maximum element in this array is :"+min);



        boolean isSorted  = false;
        int [] arr = {1,2,4,54,73,8};
        for(int i=0; i<arr.length-1; i++){
            if(arr[i]< arr[i+1]){
                isSorted = true;
                break;
            }
        }
        if(isSorted){
            System.out.println("The array is sorted");
        }
        else{
            System.out.println("The array is not sorted");
        }

    }
    
}
