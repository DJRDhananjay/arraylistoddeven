mport java.util.*;
public class Main
{
	public static void main(String[] args) {
	List<Integer>list=new ArrayList(Arrays.asList(3,4,7,9,11));
	int countodd=0;
	int counteven=0;
	for(int num:list){
	    if(num%2==0){
	        counteven++;
	    }else{
	        countodd++;
	    }
	}
	System.out.println(countodd+" is the number of odd numbers");
	System.out.println(counteven+" is the number of even numbers");
		}
}
