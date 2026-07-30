public class demo{
    public static void Count(int num){
        if(num == 0){
            System.out.print("End");
        }else{
            System.out.println(num);
            Count(num-1);
        }
    }
    public static void main(String[] args){
        int a = 10;

        Count(a);
    }
}