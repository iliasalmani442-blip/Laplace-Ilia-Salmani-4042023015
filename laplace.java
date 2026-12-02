
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static BigInteger determinant(BigInteger[][] matrix) {
        int n = matrix.length;
        if (n == 1) {
            return matrix[0][0];
        }
        if (n == 2) {
            return matrix[0][0].multiply(matrix[1][1])
                    .subtract(matrix[0][1].multiply(matrix[1][0]));
        }
        BigInteger result = BigInteger.ZERO;
        for (int j = 0; j < n; j++) {
            BigInteger[][] minor = createMinor(matrix, 0, j);
            BigInteger term = matrix[0][j]
                    .multiply(determinant(minor));
            if (j % 2 == 0) {
                result = result.add(term);
            } else {
                result = result.subtract(term);
            }
        }
        return result;
    }
    public static BigInteger[][] createMinor(
            BigInteger[][] matrix,
            int excludedRow,
            int excludedColumn) {
        int n = matrix.length;
        BigInteger[][] minor = new BigInteger[n - 1][n - 1];
        int minorRow = 0;
        for (int i = 0; i < n; i++) {
            if (i == excludedRow) {
                continue;
            }
            int minorColumn = 0;
            for (int j = 0; j < n; j++) {
                if (j == excludedColumn) {
                    continue;
                }
                minor[minorRow][minorColumn] = matrix[i][j];
                minorColumn++;
            }
            minorRow++;
        }
        return minor;
    }
    public static BigInteger[][] readMatrix(Scanner scanner) {
        List<BigInteger[]> rows = new ArrayList<>();
        int columns = -1;
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            String[] values = line.split("\\s+");
            if (columns == -1) {
                columns = values.length;
            }
            if (values.length != columns) {
                throw new IllegalArgumentException(
                        "The number of elements in each row must be equal.");
            }
            BigInteger[] row = new BigInteger[columns];
            for (int j = 0; j < columns; j++) {
                row[j] = new BigInteger(values[j]);
            }
            rows.add(row);
        }
        if (rows.isEmpty()) {
            throw new IllegalArgumentException("The matrix is empty.");
        }
        if (rows.size() != columns) {
            throw new IllegalArgumentException(
                    "The matrix must be square.");
        }
        BigInteger[][] matrix =
                new BigInteger[rows.size()][columns];
        for (int i = 0; i < rows.size(); i++) {
            matrix[i] = rows.get(i);
        }
        return matrix;
    }
    public static void printMatrix(BigInteger[][] matrix) {
        for (BigInteger[] row : matrix) {
            for (BigInteger value : row) {
                System.out.print(value + "\t");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("Enter the square matrix:");
            BigInteger[][] matrix = readMatrix(scanner);
            System.out.println("\nInput Matrix:");
            printMatrix(matrix);
            BigInteger result = determinant(matrix);
            System.out.println("\nDeterminant = " + result);
        } catch (NumberFormatException e) {
            System.out.println(
                    "Error: Matrix elements must be integers.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
