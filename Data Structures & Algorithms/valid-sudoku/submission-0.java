class Solution {
    public boolean isValidSudoku(char[][] board) {

        if (board == null || board.length == 0) { return false; }

        Map<Integer, Set<Character>> rowMap = new HashMap<>();
        Map<Integer, Set<Character>> colMap = new HashMap<>();
        Map<Integer, Set<Character>> squareMap = new HashMap<>();

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (board[row] == null || board[row].length == 0) {
                    return false;
                }
                
                char currentChar = board[row][col];
                
                if (Character.isDigit(currentChar)) {
                    int squareNumber = getSquareThatItBelongsTo(row, col);

                    if (!checkForDuplicates(rowMap, row, currentChar)) {
                        return false;
                    } 
                    
                    if (!checkForDuplicates(colMap, col, currentChar)) {
                        return false;
                    }
                    
                    if (!checkForDuplicates(squareMap, squareNumber, currentChar)) {
                        return false;
                    } 
                } 

            }
        }

        return true; 

    }

    private boolean checkForDuplicates(Map<Integer, Set<Character>> map, int key, char currentChar) {
        if (map.containsKey(key)) {
            if (map.get(key).contains(currentChar)) {
                return false;
            } else {
                map.get(key).add(currentChar);
            }
        } else {
            Set<Character> nums = new HashSet<>();
            nums.add(currentChar);
            map.put(key, nums);
        }

        return true;
    }

    private int getSquareThatItBelongsTo(int row, int col) {

        if (row >= 0 && row <= 2) {
            if (col >= 6) {
                return 3;
            } else if (col >= 3) {
                return 2;
            } else {
                return 1;
            }
        }

        if (row >= 3 && row <= 5) {
            if (col >= 6) {
                return 6;
            } else if (col >= 3) {
                return 5;
            } else {
                return 4;
            }
        }

        if (row >= 6 && row <= 8) {
            if (col >= 6) {
                return 9;
            } else if (col >= 3) {
                return 8;
            }
        }

        return 7;
    }
}
