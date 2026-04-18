import java.util.Arrays;
import java.util.Scanner;

public class BasicToAdvance{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the size of an array :- ");
        int n = sc.nextInt();
        int []arr = new int[n];
        System.out.print("Enter the elements of an array :- ");
        for(int i=0; i<arr.length; i++) arr[i]=sc.nextInt();
        


// Q1 :- Find the sum of all elements in an array.
  
                // int sum =0;
                // for(int i=0; i<n; i++){
                //     sum += arr[i];
                // }
                // System.out.println("Sum of all elements of an array :- " +sum);




// Q2 :- Find the average of array elements.

            //     int sum = 0; 
            //     for(int i=0; i<arr.length; i++){
            //         sum += arr[i];
            //     }
            //    // System.out.println("Average of an array :- " +sum/n);
            //    System.out.println("Average of an array :- " +sum/arr.length);



      
// Q3 :- Find the maximum/minimum element in an array.

            // //  // 1. for maximum:-
            // //  int max = arr[0];
            // //  for(int i=0; i<arr.length; i++){
            // //     if(arr[i]>max) max=arr[i];
            // //  }
            // //  System.out.println("Maximum element in an array :- " +max);

            //  // 2. for minimum:-
            //  int min = arr[0];
            //  for(int i=0; i<n; i++){
            //     if(arr[i]<min) min=arr[i];
            //  }
            //  System.out.println("Minimum element in an array :- "+min);




// Q4 :- Search for a given element (Linear search).

            // System.out.println("Enter the target :- ");
            // int target = sc.nextInt();
            // boolean flag = false;
            // for(int i=0; i<arr.length; i++){
            //     if(arr[i]==target){
            //         flag = true;
            //         break;
            //     }
            // }
            // if(flag) System.out.println("Target is hit :- " +target);
            // else System.out.println("Target is not hit :- " + target);




// *Q5 :- Count the occurrences of a specific element.

                // System.out.println("Enter the specific element :- ");
                // int specific_ele = sc.nextInt();
                // int count = 0;
                // for(int i=0; i<arr.length; i++){
                //     if(arr[i]==specific_ele) count++;
                // }
                // System.out.println("Specific element repeat " + count + " times");




         
// *Q6 :- Replace all  occurrences of a specific element with another number. (HCL)

                // System.out.println("Enter the specific element to replace with another no. :- ");
                // int spe_ele = sc.nextInt();
                // System.out.println("Enter the replacement no. :-");
                // int replace_no = sc.nextInt();

                // for(int ele : arr) System.out.print(ele +" ");
                // System.out.println();

                // for(int i=0; i<arr.length; i++){
                //     if(arr[i]==spe_ele) arr[i]=replace_no;
                // }
                // for(int ele : arr) System.out.print(ele +" ");
                



// Q7 :- Check if an array contains a given number.

                // System.out.println("Enter the target :- ");
                // int x = sc.nextInt();
                // boolean flag = false;
                // for(int i=0; i<arr.length; i++){
                //     if(arr[i]==x) flag = true;
                // }
                // if(flag) System.out.println("Yes, contains a given number ");
                // else System.out.println("No, the given number is not contains ");




// Q8 :- Count how many elements are even and how many are odd.

                //  int ecount = 0;
                //  int ocount = 0;
                //  for(int i=0; i<arr.length; i++){
                //     if(arr[i]%2==0) ecount++;
                //     else ocount++;
                //  }
                //  System.out.println(ecount + " elements even and " + ocount+ " elemnets odd ");



// Q9 :- Separate even and odd elements into two arrays.

            //      int ecount = 0;
            //      int ocount = 0;

            // // 1. count even and odd     
            //     for(int i=0; i<arr.length; i++){
            //         if(arr[i]%2==0) ecount++;
            //         else ocount++;
            //     }
            
            // // 2. create new array for even or odd    
            //     int []even = new int[ecount];
            //     int []odd = new int[ocount];
                 
            // // 3. fill even or odd value into an array 
            //     int e = 0, o = 0;   
            //     for(int i=0; i<arr.length; i++){
            //         if(arr[i]%2==0){
            //             even[e] = arr[i];
            //             e++;
            //         }
            //         else{
            //             odd[o] = arr[i];
            //             o++;
            //         }
            //     }

            // // 4. print    
            //     for(int ele : even) System.out.print(ele +" ");
            //     System.out.println();
            //     for(int ele : odd) System.out.print(ele +" ");






// Q10 :-Copy elements form one array to another.

                    // //  int count = 0;
                    // //  for(int i=0; i<arr.length; i++){
                    // //     if(arr[i]>=0 || arr[i]<0) count++;
                    // //  }

                    // //  int []brr =  new int[count];
                    // //  int a = 0;
                    // //  for(int i=0; i<arr.length; i++){
                    // //     brr[a] = arr[i];
                    // //     a++;
                    // //  }
                    // // System.out.print("New array is:- ");
                    // // for(int ele : brr) System.out.print(ele +" ");

                    //                  // OR

                    //  int []brr =  new int[arr.length];
                    //  int a = 0;
                    //  for(int i=0; i<arr.length; i++){
                    //     brr[a] = arr[i];
                    //     a++;
                    //  }
                    // System.out.print("New array is:- ");
                    // for(int ele : brr) System.out.print(ele +" ");  
                    
                    



// Q11 :- Merge two arrays into a third array.

                //     // 1st array pehle se bana hua hai
                //     // 2nd array
                //     System.out.print("Enter the second array size :- ");
                //     int m = sc.nextInt();
                //     int []brr = new int[m];
                //     System.out.print("Enter the second array elements :- ");
                //     for(int i=0; i<brr.length; i++) brr[i]=sc.nextInt();
 
                //     // 3rd array := Merge 1st and 2nd array
                //     int count = arr.length + brr.length;
                //     int []crr = new int[count];
                //     int x = 0;
                // // step 1 :- copy 1st array.    
                //     for(int i=0; i<arr.length; i++){
                //         crr[x] = arr[i];
                //         x++;
                //     }
                // // step 2 :- copy 2nd array.
                //     for(int i=0; i<brr.length; i++){
                //         crr[x]= brr[i];
                //         x++;
                //     }
                //     // print
                //     for(int ele : crr) System.out.print(ele +" ");





// Q12 :- Compare two arrays for equality.

                    //    // 1st array pehle se bana hua hai.
                    //    // 2nd array 
                    //    System.out.print("Enter the second array size :- ");
                    //    int m = sc.nextInt();
                    //    int []brr = new int[m];
                    //    System.out.print("Enter the elements of second array :- ");
                    //    for(int i=0; i<brr.length; i++) brr[i] = sc.nextInt();

                    // // step 1. : compare array size
                    //     boolean flag = true;
                    //     if(n!=m) flag = false;
                    //     else {
                    //         for(int i=0; i<arr.length; i++){
                    //             if(arr[i]!=brr[i]){
                    //                 flag = false;
                    //                 break;
                    //             }
                    //         }
                    //    }
                    //    // Print
                    //    if(flag) System.out.println("Yes, both arrays are equal ");
                    //    else System.out.println("No both arrays are not same ");





// Q13 :- Find the index of the first occurrence of a given element.
            
                        //   System.out.print("Enter the occurrence no. :- ");
                        //   int target = sc.nextInt();
                        //   int x = -1;
                        //   for(int i=0; i<arr.length; i++){
                        //     if(arr[i]==target){
                        //          x = i;
                        //          break;
                        //     }     
                        //   }
                        //   System.out.println("The index of the first occurrence of a given number is :- "+x);





// Q14 :- Find the index of the last occurrence of a given element.

                        //    System.out.print("Enter the occurrence no. :- ");
                        //    int target = sc.nextInt();
                        //    int x = -1;
                        //    for(int i=0; i<arr.length; i++){
                        //     if(arr[i]==target) x=i;
                        //    }
                        //    System.out.println("The index of the last occurrence of a given number is :- "+x);






// Q15 :- Shift all elements to the LEFT by one position.         

                            // for(int i=0; i<n-1; i++){              
                            //     arr[i]=arr[i+1];                    
                            // }        
                            //                  // OR
                            //                                     // for(int i=1; i<n; i++){
                            //                                     // arr[i-1]=arr[i];
                            //                                     // }

                            // for(int ele : arr) System.out.print(ele +" ");





// Q16 :- Shift all elements to the RIGHT by one position.     

                            // for(int i=n-1; i>0; i--){
                            //     arr[i]=arr[i-1];
                            // }
                            //                  // OR
                            //                                     //  int temp = arr[0];
                            //                                     //  for(int i=n-1; i>0; i--){
                            //                                     //     arr[i]=arr[i-1];
                            //                                     //  }
                            //                                     //  arr[0]=temp;

                            // for(int ele : arr) System.out.print(ele +" ");






// Q17 :- Sort an array in a ASCENDING order. 

                        //    for(int i=0; i<n; i++){
                        //     for(int j=i+1; j<n; j++){
                        //         if(arr[i]>arr[j]){
                        //             int temp = arr[i];
                        //             arr[i]=arr[j];
                        //             arr[j]=temp;
                        //         }
                        //     }
                        //    }
                        //    for(int ele : arr) System.out.print(ele +" ");





// Q18 :- Sort an array in a DESCENDING order.                          

                            // for(int i=0; i<n; i++){
                            //     for(int j=i+1; j<n; j++){
                            //         if(arr[i]<arr[j]){
                            //             int temp = arr[i];
                            //             arr[i]=arr[j];
                            //             arr[j]=temp;
                            //         }
                            //     }
                            // }
                            // for(int ele : arr) System.out.print(ele + " ");




                       
// Q19 :- Find the second largest element in an array. 
 
                            //   int max = arr[0];
                            //   for(int i=0; i<arr.length; i++){
                            //     if(arr[i]>max) max=arr[i];
                            //   }
                            //   System.out.println("First maximum element is :- " +max);

                            //   int smax = Integer.MIN_VALUE;
                            //   for(int i=0; i<arr.length; i++){
                            //     if(arr[i]>smax  && arr[i]!=max) smax = arr[i];
                            //   }
                            //   System.out.println("Second maximum element is :- " + smax);





// Q20 :- Find the second smallest element in an array.     

                                //  int min = arr[0];
                                //  for(int i=0; i<arr.length; i++){
                                //     if(arr[i]<min) min=arr[i];
                                //  }
                                //  System.out.println("First smallest element in an array is :- " +min);

                                //  int smin = Integer.MAX_VALUE;
                                //  for(int i=0; i<arr.length; i++){
                                //     if(arr[i]<smin && arr[i]!=min) smin=arr[i];
                                //  }
                                //  System.out.println("Second smallest element in an array is :- "+smin);






// *Q21 :- Remove duplicates from an array.

                                
                            //     for(int i=0; i<arr.length; i++){
                            //     boolean duplicate = false;
                            //     for(int j=0; j<i; j++){
                            //         if(arr[i]==arr[j]){
                            //             duplicate = true;
                            //         }
                            //     }
                            //     if(!duplicate ){
                            //         System.out.print(arr[i]+" ");
                            //     }
                            //    }






// *Q22 :- Count frequency of each elements. 

                                // Arrays.sort(arr);
                                 
                                // int count = 1;
                                // for(int i = 0; i<arr.length-1; i++) {
                                //     if(arr[i] == arr[i+1]) count++;
                                //     else {
                                //         System.out.println(arr[i] + " :=> " + count);
                                //         count = 1;
                                //     }
                                // }

                                // // last element ke liye
                                // System.out.println(arr[arr.length - 1] + " :=> " + count);






// Q23 :- Reverse an array in place without using extra space. 

                        //1. Reverse an array without using extra space.

                                //  for(int i=0; i<n/2; i++){
                                //     int temp = arr[i];
                                //     arr[i]=arr[n-i-1];
                                //     arr[n-i-1]=temp;
                                //  }
                                // System.out.print("Reverse an array without using extra space :- ");
                                // for(int ele : arr) System.out.print(ele +" ");
                    
                                              // OR

                                // int i=0, j=n-1;
                                // while(i<j){
                                //     int temp = arr[i];
                                //     arr[i]=arr[j];
                                //     arr[j]=temp;

                                //     i++;
                                //     j--;
                                //  }
                                // System.out.print("Reverse an array without using extra space :- ");
                                // for(int ele : arr) System.out.print(ele +" ");


                                                  // OR

                        //2. Reverse an array using extra space    
        
                                // int []brr = new int[n];
                                // int x = 0;
                                // for(int i=n-1; i>=0; i--){
                                //     brr[x]=arr[i];
                                //     x++;
                                // }
                                // System.out.print("Reverse an array using extra space :- ");
                                // for(int ele : brr) System.out.print(ele +" ");





// Q24 :- Rotate an array by K position to the right.      

                            //        System.out.print("Enter the value of K :- ");
                            //        int k = sc.nextInt();
                            //        k = k % n;

                            //        rotate(arr, 0, (n-k-1));
                            //        rotate(arr, (n-k), n-1);
                            //        rotate(arr, 0, n-1);

                            //        System.out.print("Rotate an array by k = "+ k + " position to the right :- ");
                            //        for(int ele : arr) System.out.print(ele +" ");

                            // }       

                            //         public static void rotate(int arr[], int i, int j){
                            //             while(i<j){
                            //                 int temp = arr[i];
                            //                 arr[i] = arr[j];
                            //                 arr[j] = temp;

                            //                 i++;
                            //                 j--;
                            //             }
                            //         }






// Q25 :- Rotate an array by K position to the left.   

                            //      System.out.print("Enter the value of K (means how many times rotate array) :- ");
                            //      int k = sc.nextInt();
                            //      k=k%n;

                            //      rotate(arr,0, k-1);
                            //      rotate(arr, k, n-1);
                            //      rotate(arr, 0, n-1);

                            //      System.out.print("Rotate an array by k = "+ k + " position to the left :- ");
                            //      for(int ele : arr) System.out.print(ele +" ");

                            // }                    

                            //      public static void rotate(int arr[], int i, int j){
                            //         while(i<j){
                            //             int temp = arr[i];
                            //             arr[i]=arr[j];
                            //             arr[j]=temp;

                            //             i++;
                            //             j--;
                            //         }
                            //     }






// Q26 :- Find the largest three elements in an array.

                                //   int fmax=Integer.MIN_VALUE;
                                //   int smax=Integer.MIN_VALUE;
                                //   int tmax=Integer.MIN_VALUE;

                                //   for(int i=0; i<n; i++) if(arr[i]>fmax) fmax=arr[i];
                                //   for(int i=0; i<n; i++) if(arr[i]>smax && arr[i]!=fmax) smax=arr[i];
                                //   for(int i=0; i<n; i++) if(arr[i]>tmax && arr[i]!=fmax && arr[i]!=smax) tmax=arr[i];

                                //   System.out.println("Largest three elements in an array are :- " +fmax +", " +smax +", " +tmax);





// Q27 :- Find the smallest three elements in an array.

                                //  int fmin = Integer.MAX_VALUE;
                                //  int smin = Integer.MAX_VALUE;
                                //  int tmin = Integer.MAX_VALUE;

                                //  for(int i=0; i<n;   i++) if(arr[i]<fmin) fmin=arr[i];
                                //  for(int i=0; i<n; i++) if(arr[i]<smin && arr[i]!=fmin) smin=arr[i];
                                //  for(int i=0; i<n; i++) if(arr[i]<tmin && arr[i]!=fmin && arr[i]!=smin) tmin=arr[i];
                                
                                //  System.out.println("Smallest three elements in an array are :- " +fmin +", "  +smin +", " +tmin);





// Q28 :- Find the sum of even and sum of odd elements separately.

                                //    int esum = 0, osum = 0;
                                //    for(int i=0; i<arr.length; i++){
                                //     if(arr[i]%2==0) esum += arr[i];
                                //     else osum += arr[i];
                                //    }
                                //    System.out.println("Sum of even is :- "+esum);
                                //    System.out.println("Sum of odd is :- "+osum);





// Q29 :- Replace negative numbers with zero.

                                //   for(int i=0; i<n; i++){
                                //     if(arr[i]<0) arr[i]=0;
                                //   }
                                //   System.out.print("After replacing all negatives with zeroes :- ");
                                //   for(int ele : arr) System.out.print(ele +" ");




// Q30 :- Replace all zeroes with ones.
                            
                                // for(int i=0; i<arr.length; i++){
                                //     if(arr[i]==0) arr[i]=1;
                                // }
                                // System.out.print("After replacing all zeroes with ones :- ");
                                // for(int ele : arr) System.out.print(ele + " ");
                                  





// Q31 :- Find the difference between the largest and smallest element.

                                //   int min = Integer.MAX_VALUE;
                                //   int max = Integer.MIN_VALUE;

                                //   for(int i=0; i<arr.length; i++) if(arr[i]<min) min=arr[i];
                                //   for(int i=0; i<arr.length; i++) if(arr[i]>max) max=arr[i];

                                //   System.out.println("The difference between the largest element i.e. "+max+" and smallest element i.e. "+min+" is = "+ max+"-"+min +" => "+ (max-min));






// Q32 :- Find all pairs of elements whose sum is equal to a given number.

                                // System.out.print("Enter the number :- ");
                                //  int given_num = sc.nextInt();

                                //  for(int i=0; i<arr.length; i++){
                                //     for(int j=i+1; j<arr.length; j++){
                                //         if(arr[i]+arr[j]==given_num) System.out.println("All the pairs of elements whose sum is equal to a given number is :- " + arr[i] +","+arr[j]);
                                //     }
                                //  }






                        
// Q33 :- Check if an array is sorted (ascending).

                            //    boolean flag = true;
                            //    for(int i=0; i<arr.length-1; i++){
                            //     if(arr[i]>arr[i+1]){
                            //         flag = false;
                            //         break;
                            //     }
                            //    }
                            //    if(flag) System.out.println("Yes, An array is sorted");
                            //    else System.out.println("No, An array is not sorted ");







// Q34 :- Count the number of elements greater than a given number.

                            //  System.out.print("Enter a number :- ");
                            //  int given_num = sc.nextInt();

                            //  int count = 0;
                            //  for(int i=0; i<arr.length; i++){
                            //     if(arr[i]>given_num) count++;
                            //  }
                            //  System.out.println(" Numbers are greater than " + given_num + " are :- "+count);







// Q35 :- Move all zeroes to the end without changing order of other elements.

                    //1. with changing order of other elements.
                            //  int i=0, j=n-1;
                            //  while(i<j){
                            //     if(arr[i]!=0) i++;
                            //     else if(arr[j]==0) j--;
                            //     else if(arr[i]==0 && arr[j]!=0){
                            //         int temp=arr[i];
                            //         arr[i]=arr[j];
                            //         arr[j]=temp;
                            //     }
                            //  }
                            // for(int ele : arr) System.out.print(ele +" ");
 
                                               // OR

                    //2. without changing order of other elements.    
                            // int j=0;
                            // for(int i=0; i<arr.length; i++){
                            //     if(arr[i]!=0){
                            //         arr[j]=arr[i];
                            //         j++;
                            //     }
                            // }
                            // while(j<arr.length){
                            //     arr[j]=0;
                            //     j++;
                            // }
                            // for(int ele : arr) System.out.print(ele +" ");







// *Q36 :- Rearrange array so that positive and negative numbers alternate. 
             // (Ye code properly working nhi hai).

                        //    int[] brr = new int[n];
                        //     int j = 0, k = 1;

                        //     for(int i = 0; i < n; i++)
                        //     {
                        //         if(arr[i] >= 0 && j < n)
                        //         {
                        //             brr[j] = arr[i];
                        //             j += 2;
                        //         }
                        //         else if(arr[i] < 0 && k < n)
                        //         {
                        //             brr[k] = arr[i];
                        //             k += 2;
                        //         }
                        //     }

                        //     // print
                        //     for(int x : brr)
                        //         System.out.print(x + " ");






// Q37 :- Find the majority element (element occurring more than n/2 times).   

                                // int m = n/2;
                                // int majority_ele = -1;

                                // for(int i=0; i<n; i++){
                                //     int count = 0;
                                //     for(int j=0; j<n; j++){
                                //       if(arr[i]==arr[j]) count++;
                                //     }
                                //     if(count>m){
                                //         majority_ele=arr[i];
                                //         break;
                                //     }
                                // }
                                // if(majority_ele!=-1) System.out.println("Majority element is :- " +majority_ele);
                                // else System.out.println("No majority element ");






// Q38 :- Find the intersection of two arrays.   

                                    // // First array pehle se bana hua hai
                                    // // Second array
                                    // System.out.print("Enter second array length :- ");
                                    // int m = sc.nextInt();
                                    // int []brr = new int[m];
                                    // System.out.print("Enter the second array elements :- ");
                                    // for(int i=0; i<brr.length; i++) brr[i]=sc.nextInt();

                                    // // third array for storing elements
                                    // // iski length n ya m kuchh bhi rakh sakte hai kyoki common elements kam ya only equal ho sakte hai.
                                    // int []crr = new int[n];
                                    // int x=0;

                                    // for(int i=0; i<n; i++){
                                    //     for(int j=0; j<m; j++){
                                    //         if(arr[i]==brr[j]){
                                    //             crr[x]=arr[i];
                                    //             x++;
                                    //         }
                                    //     }
                                    // }
                                    // for(int i=0; i<x; i++) System.out.print(crr[i] +" ");
                                  





// Q39 :- Find the union of two arrays.  

                                //     // First array pehle se bana hua hai
                                //     // Second array  
                                //     System.out.print("Enter second array length :- ");
                                //     int m = sc.nextInt();
                                //     int []brr = new int[m];
                                //     System.out.print("Enter the second array elements :- ");
                                //     for(int i=0; i<brr.length; i++) brr[i]=sc.nextInt();

                                //     // Third array
                                //     // iski length badi hogi to n+m karna hoga
                                //     int o = n+m;
                                //     int []crr = new int[o];
                                //     int x = 0;
                                    
                                //     // first array copy
                                //     for(int i=0; i<n; i++){
                                //         crr[x]=arr[i];
                                //         x++;
                                //     }

                                //    // second array check
                                //     for(int i=0; i<m; i++){
                                //         boolean flag = false;
                                //         for(int j=0; j<x; j++) {
                                //             if(crr[j]==brr[i]){
                                //             flag = true;
                                //             break;
                                //             }
                                //         }
                                //         if(flag==false){
                                //             crr[x]=brr[i];
                                //             x++;
                                //         }
                                //     }
                                //     for(int i=0; i<x; i++) System.out.print(crr[i]+" ");






// Q40 :- Find the missing number in a sequence from 1 to n.  

                                        // System.out.print("Enter the size of an array :- ");
                                        // int n = sc.nextInt();
                                        // int []arr = new int[n-1];
                                        // System.out.print("Enter the elements of an array :- ");
                                        // for(int i=0; i<arr.length; i++) arr[i]=sc.nextInt();
        
                                        // // Sum of an given array
                                        // int sum = 0;
                                        // for(int i=0; i<arr.length; i++){
                                        //     sum+=arr[i];
                                        // }
                                        // // System.out.println(sum);

                                        // // Sum of sequential array
                                        // int tsum = 0;
                                        // for(int i=1; i<=n; i++){
                                        //     tsum += i;
                                        // }
                                        // // System.out.println(tsum);

                                        // System.out.println("The missing number is "+ (tsum-sum) +" in a sequence from 1 to "+n);






// Q41 :- Find the duplicate number in an array (with one duplicate). 

                                        //    boolean flag = false;
                                        //    for(int i=0; i<arr.length; i++){
                                        //     for(int j=i+1; j<arr.length; j++){
                                        //         if(arr[i]==arr[j]){
                                        //             System.out.println("The duplicate number in an array is :- "+arr[i]);
                                        //             flag = true;
                                        //             break;
                                        //         }
                                        //     }
                                        //    }
                                        //    if(flag==false) System.out.println("No duplicate number in an array.");
                                         





// Q42 :- Find the element that appears only once while others appear twice. 
//                                           OR
//        Find the unique element where every other element appears exactly twice.

                                        // int count;
                                        // boolean flag = false;
                                        // for(int i=0; i<arr.length; i++){
                                        //     count=0;  // Important (because har baar count reset ho raha hai zero se.)
                                        //     for(int j=0; j<arr.length; j++){
                                        //         if(arr[i]==arr[j]) count++;
                                        //     }
                                        //     if(count==1){
                                        //          System.out.println("The Unique element is :- "+arr[i]);
                                        //          flag=true;
                                        //     }
                                        //  }
                                        //  if(flag==false) System.out.println("No unique element. ");





// *Q43 :- Find the sub array with maximum sum (Kadane's algorithm). 

                                        // Method 1 : Simple Brute Force
                                            // int max = arr[0];
                                            // for(int i=0; i<n; i++){
                                            //     int sum = 0;
                                            //     for(int j=i; j<n; j++){
                                            //         sum = sum + arr[j];
                                            //         if(sum > max) max = sum;
                                            //     }
                                            // }
                                            // System.out.println("Maximum Sum = " + max);


                                        // Method 2 : Kadane's Algorithm
                                            // int max = arr[0];
                                            // int sum = 0;
                                            // for(int i=0; i<n; i++){
                                            //     sum = sum + arr[i];
                                            //     if(sum > max)
                                            //         max = sum;

                                            //     if(sum < 0)
                                            //         sum = 0;
                                            // }
                                            // System.out.println("Maximum Sum = " + max);

                                 





// Q44 :- Count the number of sub array with a given sum.   

                                                // System.out.print("Enter target sum: ");
                                                // int target = sc.nextInt();

                                                // int count = 0;
                                                // for(int i = 0; i < n; i++){
                                                //     int sum = 0;
                                                //     for(int j = i; j < n; j++){
                                                //         sum = sum + arr[j];
                                                //         if(sum == target)
                                                //             count++;
                                                //     }
                                                // }
                                                // System.out.println("Total subarrays = " + count);






// Q45 :- Find the length of the longest sub array with all distinct elements.                    

                                                        int max = 0;
                                                        for(int i=0; i<n; i++){
                                                            int count = 0;
                                                            for(int j=i; j<n; j++){
                                                                boolean flag = false;
                                                                for(int k=i; k<j; k++){
                                                                    if(arr[k] == arr[j]){
                                                                        flag = true;
                                                                        break;
                                                                    }
                                                                }
                                                                if(flag == true)
                                                                    break;
                                                                count++;
                                                                if(count > max)
                                                                    max = count;
                                                            }
                                                        }
                                                        System.out.println("Longest Length = " + max);


 






     }
}