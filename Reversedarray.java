class Reversedarray{
    public static void main(String[] args) {
        int[] arr={1,3,5,7,9};
        int left=0;
        int right=arr.length-1;
        System.out.println("Reversed array is:");
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;

        } for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}