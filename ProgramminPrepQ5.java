import java.util.Scanner;

public class ProgramminPrepQ5{
	
	public static int add(int input1,int input2){
		return input1+input2;
	}
	
	public static int multiply(int input1,int input2){
		return input1*input2;
	}
	
	public static int square(int input1){
		return input1*input1;
	}
	
	
public static void main(String[] args){

	    int input[] = new int[4];
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter 4 numbers: ");
		for(int i=0; i<4; i++){
			input[i] = sc.nextInt();
		}
		
		int result[] = new int[2];
		
		result[0] = multiply(input[0],input[1]);
		result[1] = multiply(input[2],input[3]);
		
		int finalResult = add(result[0],result[1]);
		
		System.out.print("Result: "+ finalResult);
		
		sc.close();
		  
		}
		
			
}
		






