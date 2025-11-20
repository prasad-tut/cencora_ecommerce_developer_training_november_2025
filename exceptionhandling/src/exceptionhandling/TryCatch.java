package exceptionhandling;

public class TryCatch {
	public static void main(String[] args) {
		//String[]tickets= {"Bug found in UI","Cloud access required","Cannot connect to the RDP","Water in Pantry finished"};
		int[]tickets= {10,20,30,40,50};
		try {
			System.out.println(tickets[0]/0);
		}catch(ArrayIndexOutOfBoundsException e1) {
			//System.out.println(e1);
			//System.out.println(e1.getMessage());
			e1.printStackTrace();
		}catch(ArithmeticException e2) {
			//System.out.println(e2.getCause());
			System.out.println(e2.getMessage());
		}
		catch(Exception e) {
			System.out.println(e);
		}
		finally {
			System.out.println("Processing over");
		}
	}
}