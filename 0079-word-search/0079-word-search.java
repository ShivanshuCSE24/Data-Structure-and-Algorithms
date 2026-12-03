class Solution {

    public boolean dfs(char[][] board, String word, int r, int c, int k){

        if(k == word.length()) return true;

        if(r < 0 || c < 0 || r >= board.length|| c >= board[0].length){
            return false;
        }

        if(board[r][c] != word.charAt(k)){
            return false;
        }
        char temp = board[r][c];
        board[r][c]= '-';
        boolean found = 
            dfs(board, word, r - 1, c, k + 1) ||
            dfs(board, word, r + 1, c, k + 1) ||
            dfs(board, word, r, c - 1, k + 1) ||
            dfs(board, word, r, c + 1, k + 1);

        board[r][c] = temp;
        //System.out.print(temp);

        return found;
    }
    public boolean exist(char[][] board, String word) {
    
        int m = board.length;
        int n = board[0].length;

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {

                if(board[i][j] == word.charAt(0)) {
                    if(dfs(board, word, i, j, 0)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}