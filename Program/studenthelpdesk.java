import java.util.*;

public class studenthelpdesk{

static Queue<String> queryQueue = new LinkedList<>();
static Stack<String> keywordStack = new Stack<>();
static LinkedList<String> faqList = new LinkedList<>();
static String[] queries = new String[100];
static int queryCount =0;

public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int choice;
do{
    System.out.println("Rashmi TC");
System.out.println("\n === Student Help Desk System ===");
System.out.println("1. Submit a new query");
System.out.println("2. View and resolve next query");
System.out.println("3. View recent keyword");
System.out.println("4. Undo last keyword");
System.out.println("5. View all FAQs");
System.out.println("6. Add an FAQ");
System.out.println("7. Remove an FAQ");
System.out.println("8. Exit");
System.out.println("Enter the choice:");
choice = sc.nextInt();
sc.nextLine();

switch(choice){
case 1: submitQuery(sc);
break;
case 2: resolveQuery();
break;
case 3: viewEecentKeyword();
break;
case 4: undoKeyword();
break;
case 5: viewFAQs();
break;
case 6: addFAQ(sc);
break;
case 7: removeFAQ(sc);
break;
case 8: System.out.println("Exiting System, Thank You!");
break;
default: System.out.println("Invalid choice. Try again.");

}
}
while(choice !=8);
sc.close();
}

//Submitting a new query
static void submitQuery(Scanner sc){
System.out.println("Enter your name: ");
String name = sc.nextLine();

System.out.println("Enter your email: ");
String email = sc.nextLine();

if(!email.contains("@") && !email.endsWith(".com")){
System.out.println("Invalid email format.");
return;
}
System.out.println("Enter your query");
String query = sc.nextLine(); 
queries[queryCount++] = query;
queryQueue.offer("From: " + name + ", Email : "+ email + " | Query: " + query); 
System.out.println("From: " + name + ", Email : "+ email + " | Query: " + query); 

//Extract Keyword and push onto stack
String[] words = query.split(" ");
for(String word : words){
if(word.length() > 3){
keywordStack.push(word.toLowerCase());
}
}
System.out.println("Query submitted successfully!");
}

//Removing query from queue
static void resolveQuery(){
if(queryQueue.isEmpty()){
System.out.println("No queries to resolve.");
} else{
String resolved = queryQueue.poll();
System.out.println("Resolved Query: " + resolved);
}
}

//Viewing the recent Keyword
static void viewEecentKeyword(){
if(keywordStack.isEmpty()){
System.out.println("No keyword yet.");
}
else{
System.out.println("Recent Keyword: " + keywordStack.peek());
}
}

//Undoing last Keyword
static void undoKeyword(){
if(keywordStack.isEmpty()){
System.out.println("No keyword yet.");
}
else{
System.out.println("Undo last Keyword: " + keywordStack.pop());
}
}

//Viewing all FAQs
static void viewFAQs(){
if(faqList.isEmpty()){
System.out.println("No FAQs available.");
}
else{
System.out.println("--- FAQs--");
for(String faq : faqList){
System.out.println("- " + faq);
}
}
} 

//Adding a FAQ
static void addFAQ(Scanner sc){
System.out.println("Enter FAQ to add: ");
String faq = sc.nextLine();
faqList.add(faq);
System.out.println("FAQ added.");
}

//Removing a FAQ
static void removeFAQ(Scanner sc){
System.out.println("--- FAQs--");
for(int i=0; i<faqList.size(); i++){
System.out.println((i + 1) + " " +  faqList.get(i));
}

System.out.println("Enter the FAQ number to remove:");
int number = sc.nextInt();

if(number <= faqList.size()){
faqList.remove(number-1);
System.out.println("FAQ removed.");
}
else{
System.out.println("FAQ Not Found.");
}

}

}