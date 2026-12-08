class Solution {
    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == word.charAt(0) && fun(board, word, i, j, 0))
                    return true;
            }
        }
                    return false;


    }

    public boolean fun(char[][]board,String word,int i,int j,int count){
        if(count==word.length())return true;
        if(i==-1||j==-1||i==board.length||j==board[0].length||board[i][j]!=word.charAt(count))return false;
        char temp = board[i][j];
        board[i][j]='*';
        boolean Found=(fun(board,word,i,j+1,count+1)||fun(board,word,i,j-1,count+1)||fun(board,word,i-1,j,count+1)||fun(board,word,i+1,j,count+1));
       
       board[i][j]=temp;
       
        return Found;

        
    }
}