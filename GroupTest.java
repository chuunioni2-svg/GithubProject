
//Samanth Jain, David Liao, 12/3/24
import java.io.*;
import java.util.*;
public class GroupTest{


public static void main(String[]args){
long time_o = System.nanoTime();
String gut_1 = "";
String gut_2 = "";
String gut1_a = "";
String gut2_a = "";
String line;
//Capitalizing and replacing all vowels in the read text files
try(BufferedReader br = new BufferedReader(new FileReader("gut1.txt"))){
	while((line = br.readLine()) != null){
		gut_1 += line;
		line = line.replace("A", "@");
		line = line.replace("E", "3");
		line = line.replace("I", "!");
		line = line.replace("O", "0");
   		line = line.replace("S", "$");
		gut1_a += line.toUpperCase();



		}


	}catch(Exception e){




		}
try(BufferedReader br = new BufferedReader(new FileReader("gut2.txt"))){
	while((line = br.readLine()) != null){
		gut_2 += line;
		    line = line.replace("A", "@");
		    line = line.replace("E", "3");
		    line = line.replace("I", "!");
		    line = line.replace("O", "0");
   			line = line.replace("S", "$");
			gut2_a += line.toUpperCase();



		}


	}catch(Exception e){




		}

try (FileWriter fw = new FileWriter("gut1.txt", true)) {
            fw.write(gut1_a);
        } catch (Exception e) {}


try (FileWriter fw = new FileWriter("gut2.txt", true)) {
            fw.write(gut2_a);
        } catch (Exception e) {}

long time_f = System.nanoTime();

System.out.println((time_f- time_o)/Math.pow(10,9));

}







}