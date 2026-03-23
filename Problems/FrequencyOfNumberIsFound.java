import java.util.Scanner;

public class FrequencyOfNumberIsFound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int num = sc.nextInt();
        System.out.println("Enter the digit to find:");
        int d = sc.nextInt();
        int count = 0;
        boolean found = false;

        while (num > 0) {
            int r = num % 10;
            if (r == d) {
                found = true;
                count++;
            }
            num /= 10;
        }

        if (found) {
            System.out.println("PRESENT");
            System.out.println(count);
        } else {
            System.out.println("NOT PRESENT");
        }
    }
    
}




/*
122232  ---> 2  --->4 times
12345  --->7   ---->0  times
DECLARE num:INTEGER
DECLARE d:INTEGER
DECLARE r:TNTEGER
DECLARE COUNT:INTEGER
DECLARE found:BOOLEAN
found:=true
READ num
read d
set count=0
WHILE num>0
    r:=num % 10 
    IF r==d THEN 
    FOUND== TRUE
    INCREMENT COUNT
    BREAK
    ENDIF
    num:=num/10
ENDWHILE
IF found==true THEN
    PRINT "PRESENT"
    PRINT count
    else
        PRINT "NOT PRESENT"
        PR


*/