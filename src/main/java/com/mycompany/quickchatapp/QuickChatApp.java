/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchatapp;
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author ST10536853
 */
public class QuickChatApp {

    private static Object messageHandler;
    
    //Stored all sent messages
    private static ArrayList <String> sentMessages = new ArrayList<>();
    //Stores all disregarded messages
    private static ArrayList <String> disregardedMessages = new ArrayList<>();
    //Stores all stored messages
    private static ArrayList <String> storedMessages = new ArrayList<>();
    //Stores all generated message hashes
    private static ArrayList <String> messageHashes = new ArrayList<>();
    //Stores all generated message IDs
    private static ArrayList <String> messageIDs = new ArrayList<>();
    //Stores recpient numberd
    private static ArrayList <String> recipients = new ArrayList<>();
    private static String messageID;
    private static String messageHash;

    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     login login = new login();
     
     
     //Declaring variables
     String name;
     String surname;
     String username;
     String password;
     String message;
     String cellphoneNumber;
    
     
     //inputs
        System.out.println("Enter your name");
        name = input.nextLine();
        System.out.println("Enter your surname");
        surname = input.nextLine();
        System.out.println("Create a username");
        username = input.nextLine();
       
     //Validate
     if(login.checkusername(username)){
         System.out.println("Username successfully captured");
     }else{System.out.println("Username is not correctly formatted; please ensure that your username contains an underscore more thanfive characters in length.");
    }
   //Prompt user to enter their details
        System.out.println("Enter your password");
     password = input.nextLine();
     
     //validate
     if(login.checkPasswordComplexity(password)){
         System.out.println("Password successfully captured."); 
     }else {
         System.out.println("Password is not correctly formatted, please ensure that the pasword contains at least eight characters, a capital letter, a number and a special character.");
     }  
     
     System.out.println("Enter your cellphone number");
      cellphoneNumber = input.nextLine();
      
      //validate
      if(login.checkcellphoneNumber(cellphoneNumber)){
          System.out.println("Cellphone number successfully added");
     }else{
          System.out.println("Cellphone not correctly formatted or does not contain international code");
      }
    
      //Display the registration status
        System.out.println(login.registrationUser(name,surname,username,password,cellphoneNumber));
        
        //Declare temporary variables to allow user to login
        String loginUsername, loginPassword;
        
        System.out.println("**********LOGIN************");
        
        System.out.println("Please enter your login username");
        loginUsername = input.nextLine();
        System.out.println("Please enter your login password");
        loginPassword = input.nextLine();
        
        System.out.println(login.returnLoginStatus(name, surname, username, password, loginUsername, loginPassword));
     
       runQuickChatMenu(input);
    }
          //Method to run the message menu
       public static void runQuickChatMenu (Scanner input){
    
        int messageCount = 0;
          
        System.out.println("Please enter how many messages you want to send");
        int messageNum = input.nextInt();
        input.nextLine();
        
        //Loop for each message
        for(int i=0; i< messageNum; i++){
           System.out.println("Message" + (messageCount+1) +"---");
            
           System.out.println("Enter recipient number (start with +27 or 0):");
           String messageRecipient = input.nextLine();
            
           System.out.println("Enter message (maximum of 250 words):");
           String text = input.nextLine();
           Message messageHandler = new Message (messageNum, messageID, messageRecipient, text, messageHash);
           
            //Message object
            messageID = messageHandler.messageID;
            messageHash = messageHandler.messageHash;
            
            //Display message details
            System.out.println("Message ID" + messageHandler.getMessageID());
            System.out.println("Message Hash" + messageHandler.getMessageHash());
            System.out.println("Recipient" + messageRecipient);
            System.out.println("Message" + text);
            System.out.println(messageHandler.checkRecipientNumber());
            
            //Menu options
            System.out.println("1. Send Message");
            System.out.println("2. Disregard message");
            System.out.println("3. Store message to send later");
            System.out.println("choose option");
            int choice = input.nextInt();
            input.nextLine();
            
            //Process choice
            int sentMessage;
            String result;
            result = messageHandler.sentMessage(choice);
            System.out.println("result");
            
            if(choice == 1){
            sentMessages.add(text);
            recipients.add(messageHandler.getMessageID());
            messageIDs.add(messageHandler.getMessageID());
            messageHashes.add(messageHandler.getMessageHash());
            
            System.out.println(messageHandler.sentMessage(choice));
            
            messageCount++;
             
            }else if(choice == 2){
                disregardedMessages.add(text);
                System.out.println("Message deleted");
            }else if(choice == 3){
                storedMessages.add(text);
                recipients.add(messageRecipient);
                messageIDs.add(messageHandler.getMessageID());
                messageHashes.add(messageHandler.getMessageHash());
                
                System.out.println(messageHandler.sentMessage(choice));
                System.out.println("Message stored");
            }
            //Reveal asll sent messages at the end
            System.out.println("\n----Sent Messages----");
            System.out.println(messageHandler.printMessage());
            
            System.out.println("Total messages sent:" +i );
        } 
           System.out.println("\n======QuickChat Menu=====");  
           System.out.println("1. Send message"); 
           System.out.println("2. Disregarded message");
           System.out.println("3. Store message to send later");
           System.out.println("4. Store messages");
           System.out.println("5. Exit");
           System.out.println("Choose an option");
           
           int choice = input.nextInt();
           input.nextLine();
       }    
        public static void displayStoredMessages(){
            for(String message : storedMessages){
                System.out.println(message);
           }    
           public static void displayLongestStoredMessage(){
               String longest = "";
               for (String message : storedMessages){
               if (message.length() > longest.length()){
                   longest = message;
               }
           }
               System.out.println("Longest message: " + longest);
           } 
           public static void displayReport(){
               for (int i = 0 < sentMessages.size(); i++){
                   System.out.println("Message Hash: " + messageHashes.get(i));
                   System.out.println("Recipient: " + recipients.get(i));
                   System.out.println("Message: " + sentMessages.get(i));
                   System.out.println("-----------------------------");
               }
           }
        }


 

  

