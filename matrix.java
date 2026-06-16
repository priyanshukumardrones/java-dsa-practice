myCompiler
myCompiler
Java
Matrix code
Priyanshu_Kumar
·
1 second ago

English

Recent

P
Priyanshu_Kumar
Files
Main.java
Sponsored: Filestack
All-in-one solution for upload. Process and transform files with AI capabilities. Get started.
www.filestack.com
Ads by EthicalAds
1
2
3
4
5
6
7
8
9
10
11
12
13
14
15
16
17
18
19
20
21
22
23
24
25
26
27
28
29
30
31
32
33
34
35
36
37
38
39
40
41
42
import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the num of rows");
        int rows = sc.nextInt();

        System.out.println("Enter the num of cols");
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];

        System.out.println("Enter the MATRIX elements");

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int[] arr = new int[rows * cols];
        int index = 0;

        for(int i = 0; i < rows; i++) {
            for(int j = 0; j < cols; j++) {
                arr[index] = matrix[i][j];
                index++;
            } 
        }

        System.out.println("1D array");

        for(int num : arr) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}