import java.io.*;
import java.util.Scanner;
public class fileencrypter {
    final String alpha="abcdefghijklmnopqrstuvwxyz";
    final String beta=alpha.toUpperCase();
    private static int[] key;
    char encrypt(char c,int shiftKey){
        char replaceVal='\0';
        int a=(int)c;
        if(a>=97 && a<=122){   
            int charPosition=alpha.indexOf(c);
            int keyVal=(shiftKey+charPosition)%26;
            replaceVal=alpha.charAt(keyVal);
        }
        else if(a>=65 && a<=90){
            int charPosition=beta.indexOf(c);
            int keyVal=(shiftKey+charPosition)%26;
            replaceVal=beta.charAt(keyVal);
        }
        else{
            replaceVal=c;
        }
        return replaceVal;
    }
    void encryptFile(String filename,String filename1) throws IOException{
        BufferedReader br=new BufferedReader(new FileReader(filename));
        BufferedWriter bw=new BufferedWriter(new FileWriter(filename1));
        String s=br.readLine();
        key=new int[s.length()];
        while(s!=null){
            char[] ch=s.toCharArray();
            for(int i=0;i<ch.length;i++){
                key[i]=(int)(Math.random()*26);
                System.out.println("key for "+ch[i]+" is "+key[i]);
                ch[i]=encrypt(ch[i], key[i]);
            }
            s=new String(ch);
            bw.write(s);
            bw.newLine();
            s=br.readLine();
        }
        br.close();
        bw.close();
    }
    char decrypt(char c,int shiftKey){
        char replaceVal='\0';
        int a=(int)c;
        if(a>=97 && a<=122){   
            int charPosition=alpha.indexOf(c);
            int keyVal=(charPosition-shiftKey)>=0?(charPosition-shiftKey)%26:(charPosition-shiftKey)%26+26;
            replaceVal=alpha.charAt(keyVal);
        }
        else if(a>=65 && a<=90){
            int charPosition=beta.indexOf(c);
            int keyVal=(charPosition-shiftKey)>=0?(charPosition-shiftKey)%26:(charPosition-shiftKey)%26+26;
            replaceVal=beta.charAt(keyVal);
        }
        else{
            replaceVal=c;
        }
        return replaceVal;
    }
    void decryptFile(String filename,String filename1) throws IOException{
        BufferedReader br=new BufferedReader(new FileReader(filename));
        BufferedWriter bw=new BufferedWriter(new FileWriter(filename1));
        String s=br.readLine();
        while(s!=null){
            char[] ch=s.toCharArray();
            for(int i=0;i<ch.length;i++){
                System.out.println("key for "+ch[i]+" is "+key[i]);
                ch[i]=decrypt(ch[i], key[i]);
            }
            s=new String(ch);
            bw.write(s);
            bw.newLine();
            s=br.readLine();
        }
        br.close();
        bw.close();
    }
    public static void main(String[] args) throws IOException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name of file to be encrypted: ");
        String filename=sc.nextLine();
        System.out.println("Enter name of file to be written: ");
        String filename1=sc.nextLine();
        fileencrypter fe=new fileencrypter();
        fe.encryptFile(filename,filename1);
        System.out.println("File encrypted successfully");
        System.out.println("Do you want to decrypt the file: ");
        String choice=sc.nextLine();
        choice=choice.toLowerCase();
        if(choice.equals("yes")) {
            System.out.println("Enter name of file to be decrypted: ");
            filename=sc.nextLine();
            System.out.println("Enter name of file to be written: ");
            filename1=sc.nextLine();
            fe.decryptFile(filename,filename1);
            System.out.println("File decrypted successfully");
        }
        else if(choice.equals("no")){
            System.out.println("Exiting the program");
        }
        else{
            System.out.println("Invalid choice");
        }
    }
}