import java.util.*;
public class Robocreate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int H=sc.nextInt();
        int B=sc.nextInt();
        int K=sc.nextInt();
        int[] head=new int[H];
        int[] body=new int[B];
        for(int i=0;i<H;i++){
            head[i]=sc.nextInt();
        }
        for(int i=0;i<B;i++){
            body[i]=sc.nextInt();
        }
        Arrays.sort(head);
        Arrays.sort(body);
        int i=0;
        int j=0;
        while(i<H && j<B && K>0){
            if(head[i]<=body[j]){
                K--;
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        if(K==0){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
    }
}