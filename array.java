class array{
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int[] temp=new int[arr.length];
        System.out.println("Elements of array are:");
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }

        for (int i=0;i<arr.length;i++){
            temp[i]=arr[arr.length-i-1];}
        System.out.println("Reversed array is:");
        for(int i=0;i<arr.length;i++){
            arr[i]=temp[i];
            System.out.println(arr[i]);
        }

    }}
