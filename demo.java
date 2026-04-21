public class demo {
    public static void main(String[] args) {
        int n = 5;
        int pos = 2;
        int bit_mask = 1<<pos;
        int not_bit_mask = ~(bit_mask);
        int new_number = not_bit_mask & n;
        System.out.println(new_number);
    }
    
}
