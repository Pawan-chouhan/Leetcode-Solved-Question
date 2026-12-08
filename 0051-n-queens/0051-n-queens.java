
import java.util.*;

class Solution {

    public List<List<String>> solveNQueens(int n) {

        int m[][] = new int[n][n];

        List<List<String>> ans = new ArrayList<>();

        solve(m, ans, 0, n);

        return ans;
    }

    public boolean isValid(int m[][], int row, int col) {

        int r = row;
        int c = col;

        // Check upward in the same column
        while (r >= 0) {
            if (m[r][c] == 1)
                return false;
            r--;
        }

        // Check upper-left diagonal
        r = row;
        c = col;

        while (r >= 0 && c >= 0) {
            if (m[r][c] == 1)
                return false;

            r--;
            c--;
        }

        // Check upper-right diagonal
        r = row;
        c = col;

        while (r >= 0 && c < m[0].length) {
            if (m[r][c] == 1)
                return false;

            r--;
            c++;
        }

        return true;
    }

    public void solve(int m[][], List<List<String>> ans,
                      int row, int n) {

        // Base case: all rows have queens
        if (row == n) {

            List<String> curr = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                String s = "";

                for (int j = 0; j < n; j++) {

                    if (m[i][j] == 1)
                        s += 'Q';
                    else
                        s += '.';
                }

                curr.add(s);
            }

            ans.add(curr);
            return;
        }

        // Try every column in the current row
        for (int j = 0; j < n; j++) {

            if (isValid(m, row, j)) {

                m[row][j] = 1;

                solve(m, ans, row + 1, n);

                // Backtracking
                m[row][j] = 0;
            }
        }
    }
}

// import java.util.*;

// class Solution {

//     public List<List<String>> solveNQueens(int n) {

//         int m[][] = new int[n][n];

//         List<List<String>> ans = new ArrayList<>();

//         solve(m, ans, 0, n);

//         return ans;
//     }

//     public boolean isValid(int m[][], int row, int col) {

//         // Check same row on the left
//         for (int c = col - 1; c >= 0; c--) {
//             if (m[row][c] == 1) return false;
//         }

//         // Check upper-left diagonal
//         int r = row - 1;
//         int c = col - 1;

//         while (r >= 0 && c >= 0) {
//             if (m[r][c] == 1) return false;

//             r--;
//             c--;
//         }

//         // Check lower-left diagonal
//         r = row + 1;
//         c = col - 1;

//         while (r < m.length && c >= 0) {
//             if (m[r][c] == 1) return false;

//             r++;
//             c--;
//         }

//         return true;
//     }

//     public void solve(int m[][], List<List<String>> ans, int c, int n) {

//         // Base case: all columns have queens
//         if (c == n) {

//             List<String> curr = new ArrayList<>();

//             for (int i = 0; i < n; i++) {

//                 String s = "";

//                 for (int j = 0; j < n; j++) {

//                     if (m[i][j] == 1)
//                         s += 'Q';
//                     else
//                         s += '.';
//                 }

//                 curr.add(s);
//             }

//             ans.add(curr);
//             return;
//         }

//         // Try placing queen in every row
//         for (int i = 0; i < n; i++) {

//             if (isValid(m, i, c)) {

//                 m[i][c] = 1;

//                 solve(m, ans, c + 1, n);

//                 // Backtracking
//                 m[i][c] = 0;
//             }
//         }
//     }
// }

// class Solution {
//    public boolean isValid(int m[][], int r , int c){
//        int x = r, y = c;
//        //backward
//        while(y >= 0){
//            if(m[x][y] == 1)
//                 return false;
//             y--;    
//        }
//        x=r;
//        y=c;
//        //up diagonal check
//        while(x >= 0 && y >= 0){
//            if(m[x][y] == 1)
//                 return false;
//             x--;
//             y--;    
//        }
//        x=r;
//        y=c;
//        //down diagonal
//        while(x<m.length && y>=0){
//            if(m[x][y] == 1)
//             return false;
//            x++;
//            y--; 
//        }
//        return true;
//    } 
//     public void solve(int m[][],List<List<String>> ans, int c, int n) {
//        if(c==n){
//             List<String> t = new ArrayList<>(); 
//             for(int i=0; i<n; i++){
//                 String s = "";
//                 for(int j=0; j<n; j++){
//                     if(m[i][j] == 1) s += 'Q';
//                     else s += '.';
//                 }
//                 t.add(s);
//             }
//             ans.add(t);
//             return;
//         } 

//         for(int i=0; i<n; i++){
//             if(isValid(m,i,c)){
//                m[i][c] = 1;
//                solve(m,ans,c+1,n);
//                m[i][c] = 0;     
//             }
//        }
//     }
//     public List<List<String>> solveNQueens(int n) {
//         int m[][] = new int[n][n];
//         List<List<String>> ans = new ArrayList<>();
//         solve(m, ans, 0, n);
//         return ans;
//     }
// }
