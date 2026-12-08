class Solution {
    public void moveZeroes(int[] arr) {
        int n=arr.length;
        int curr=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                int temp=arr[curr];
                arr[curr]=arr[i];
                arr[i]=temp;
                curr++;
            }
        }

    }
}