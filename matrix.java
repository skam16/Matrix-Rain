import java.util.Random;
import java.util.concurrent.TimeUnit;
public class matrix
{

	public static void main(String[] args) {
	
    System.out.println("Welcome to the matrix!");
		Random random = new Random();
		
		String[] screenSaver ={"0","1","2","3","4","5","6","7","8","9","A","B","C","D","E","F","$","!","+","-","?","^",
		                    "@","*","%","#"," "," "," ","Neo"," ","T"," ","M","G","H","I","J","K","L"," ","O","P","Q","R","S","T","U","V","W","X","Y","Z"," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "," "};
		 System.out.print(screenSaver.length);
		 int [] indexes = new int[15];
		 
		 
		                    
		while(true){
		    for(int i = 0;i<indexes.length;i++){
		        indexes[i] = random.nextInt(screenSaver.length);
		    }
		    
		    System.out.printf("%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t%s\t",screenSaver[indexes[0]],screenSaver[indexes[1]],screenSaver[indexes[2]],screenSaver[indexes[3]],screenSaver[indexes[4]],screenSaver[indexes[5]],screenSaver[indexes[6]],screenSaver[indexes[7]],screenSaver[indexes[8]],screenSaver[indexes[9]],screenSaver[indexes[10]],screenSaver[indexes[11]],screenSaver[indexes[12]],screenSaver[indexes[13]],screenSaver[indexes[14]]);
		    try{TimeUnit.MILLISECONDS.sleep(100);}
		    catch(InterruptedException e){
		        System.out.println("Exception"+e);
		    }
 		}
		
		
		
	}
}