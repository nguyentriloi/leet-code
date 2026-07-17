import java.util.HashSet;
import java.util.Set;

/*
 * Valid Sudoku
 * https://leetcode.com/problems/valid-sudoku/
 *
 * Steps:
 *   1. Paste the exact method signature LeetCode gives you into this class.
 *   2. Solve it. See ../01-arrays-and-hashing/README.md for the pattern and hints.
 *   3. Test locally, then submit.
 *
 * Run:  javac 01-arrays-and-hashing/ValidSudoku.java && java -cp 01-arrays-and-hashing ValidSudoku
 */
public class ValidSudoku {

    // TODO: paste the method signature from the problem and implement it here.

    public boolean isValidSudoku(char[][] board) {

        for (char[] value : board) {
            Set<Character> rowChars = new HashSet<>();
            int rowCount = 0;
            for (char c : value) {
                if (c != '.') {
                    rowChars.add(c);
                    rowCount++;
                }
            }
            if (rowCount != rowChars.size()) return false;

        }

    }

    public static void main(String[] args) {
        // TODO: call your method with the example inputs and print/verify the output.
        System.out.println("TODO: add test cases for Valid Sudoku");
    }
}
