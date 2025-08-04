public class Odd {
public static void main(String[] args) {
int arr[]={3,2,4,2,3,5,5};
int n=arr.length;
for(int i=0;i<n;i++)
{
    int f=0;
    for(int j=0;j<n;j++)
    {
        
if(arr[i]==arr[j] & i!=j)

{
f=1;
break;
}
    }
if(f==0)
{
    System.out.println(arr[i]);
}
    }
}
}

