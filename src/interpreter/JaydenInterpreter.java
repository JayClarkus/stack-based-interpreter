package interpreter;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
import java.util.Stack;

public class JaydenInterpreter {
	
	public static Stack<Object> stack = new Stack<>();
	public static Scanner scanner = new Scanner(System.in);
	
	static Object a;
	static Object b;
	static Object answer;

	public static void main(String[] args) {
		
		// Ask for file
		System.out.println("=========================================================================");
		System.out.println("Enter the name of your file: ");
		String fileName = scanner.nextLine();
		
		// Require .jayden extension
		if (!fileName.endsWith(".jayden")) {
		    System.out.println("ERROR: file must have a .jayden extension");
		    return;
		}
		
		//Get the file
		try {
    		File importLocation = new File("code/"+fileName);
    		
    		System.out.println("=========================================================================");
    		System.out.println("EXECUTING FILE: " + importLocation.getCanonicalPath());
        	System.out.println("=========================================================================");
        	System.out.println();
    		
    		BufferedReader reader = new BufferedReader(new FileReader(importLocation));
    		
    		// Interpret the file line by line
    		String line;
    		while((line = reader.readLine()) != null) {

    			// Each word from the line is added to an array
    			// Also gets rid of any trailing whitespace
    			String[] line_commands = line.trim().split("\\s+");
    			
    			String keyWord = line_commands[0].toUpperCase();
    			
    			switch(keyWord) {
    			case "":
    				break;
    				
    			case "#":
    				break;
    				
    			case "PUSH":
    			    String dataType = line_commands[1];

    			    // Check for boolean
    			    if (dataType.equalsIgnoreCase("true") || dataType.equalsIgnoreCase("false")) {
    			        stack.push(Boolean.parseBoolean(dataType));

    			    // Check for digits (regex: optional minus sign)
    			    } else if (dataType.matches("-?\\d+")) {
    			        stack.push(Double.parseDouble(dataType));

    			    // Otherwise treat data as a string
    			    } else {
    			        stack.push(dataType);
    			    }
    			    break;
    			    
    			case "ADD":
    			    b = stack.pop();
    			    a = stack.pop();

    			    if (a instanceof Double && b instanceof Double) {
    			        answer = (Double)a + (Double)b;
    			        stack.push(answer);
    			    } else {
    			        System.out.println("ERROR: ADD requires two integers or doubles");
    			        return;
    			    }
    			    break;
    			    
    			case "SUB":
    				b = stack.pop();
    				a = stack.pop();
    				if (a instanceof Double && b instanceof Double) {
    			        answer = (Double)a - (Double)b;
    			        stack.push(answer);
    			    } else {
    			        System.out.println("ERROR: SUB requires two integers or doubles");
    			        return;
    			    }
    				break;	
    				
    			case "MUL":
    				b = stack.pop();
    				a = stack.pop();
    				if (a instanceof Double && b instanceof Double) {
    			        answer = (Double)a * (Double)b;
    			        stack.push(answer);
    			    } else {
    			        System.out.println("ERROR: MUL requires two integers or doubles");
    			        return;
    			    }
    				break;
    				
    			case "DIV":
    				b = stack.pop();
    			    a = stack.pop();
    			    if (a instanceof Double && b instanceof Double) {
    			        if ((Double)b == 0) {
    			            System.out.println("ERROR: division by zero");
    			            return;
    			        } else {
    			            stack.push((Double)a / (Double)b);
    			        }
    			    } else {
    			        System.out.println("ERROR: DIV requires two integers or doubles");
    			        return;
    			    }
    				break;
    				
    			case "POW":
    				b = stack.pop();
    				a = stack.pop();
    				if (a instanceof Double && b instanceof Double) {
    					answer = (double) Math.pow((Double)a, (Double)b);
    			        stack.push(answer);
    			    } else {
    			        System.out.println("ERROR: POW requires two integers or doubles");
    			        return;
    			    }
    				break;
    				
    			case "PRINT":
    				System.out.println(stack.pop());
    				break;
    			
    			case "STRING":
    				a = stack.pop();
    				String convert = String.valueOf(a);
    				stack.push(convert);
    				break;
    			
    			default:
    				System.out.println("ERROR: unknown command '"+keyWord+"'");
    				return;
    			}
    			
    		}
    		
    		reader.close();
    		
    		System.out.println();
    		System.out.println("=========================================================================");
    		
    	}catch(IOException e) {
    		e.printStackTrace();
    	}

	}

}
