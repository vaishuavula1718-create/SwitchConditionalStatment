import java.util.Scanner;
public class Switchcondition {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a marks:  ");
		int marks=sc.nextInt();
		char grade= 'C';
		if(marks>=76 && marks<=100) {
			grade='A';
		}
		else if(marks>=51 && marks<=75) {
			grade='B';
		}
		else if(marks>=36 && marks<=50) {
			grade ='c';
		}
		else if(marks>=35) {
			grade = 'D';
		}
		else if(marks>=0) {
			grade ='F';
		}
		else {
			System.out.println("invalid marks");
	}

      switch(grade) {
         case 'A':
    	  System.out.println("grade A");
    	  System.out.println("enter marks:75 to 100");
    	  break;
      
         case 'B':
    	  System.out.println("grade B");
    	  System.out.println("enter a marks:51 to 75");
    	  break;
         case 'c':
    	  System.out.println("grade C");
    	  System.out.println("enter a marks: 36 to 50");
    	  break;
         case 'D':
    	  System.out.println("grade D");
    	  System.out.println("enter a marks: 35");
    	  break;
         case 'F':
    	  System.out.println("grade F");
    	  System.out.println("enetr a marks: 0");
    	  break;
      }
     System.out.println("ASCII Values:"+grade+"is:"+(int)grade) ;
	}
}
enter a marks:  
92
grade A
enter marks:75 to 100
ASCII Values:Ais:65

  import java.util.Scanner;
public class dayreversenumber {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enetr a number: ");
		int num=sc.nextInt();
		
		if(num>=1 && num<=7) {
			switch(num) {
			case 1:
				System.out.println("day:Monday");
				break;
			case 2:
				System.out.println("day:Tuseday");
				break;
			case 3:
				System.out.println("day:Wedenseday");
				break;
			case 4:
				System.out.println("day:Thursday");
				break;
			case 5:
				System.out.println("day:friday");
				break;
			case 6:
				System.out.println("day:saturday");
				break;
			case 7:
				System.out.println("day:sunday");
			}
		}else {
			System.out.println("day: invalid day");
		}
      int temp=num;
     int reverse=0;
      while(temp!=0) {
    	  int digit =temp%10;
    	  reverse =reverse*10+digit;
    	  temp=temp/10;
      }
      System.out.println("reverse of number:"+reverse );
    	  
      }
 	}


enetr a number: 
4
day:Thursday
reverse of number:4

 
