package oops_skill;

public class type_convertion {
	public static void main(String[] args){
        byte b = 5;
        short s = b;
        int i = s;
        long l = i;
        float f = l;
        double d = f;
        char ch = 'A';
        int num = ch;
        System.out.println("double: " + d);
        System.out.println("char to int: " + num);
    }

}
