class swapnumbers {
    public static void main(String[] args) {
        int a= 10, b = 20;
        System.out.println("Before Swapping: a = " + a + ", b = " + b);
        int c = a;
        int d = b;
        a = d;
        b = c;
        System.out.println("After Swapping: a = "+ a + ", b = "+ b);
    }
    
}
