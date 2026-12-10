
import com.example.exception.NoSquareException;
import com.example.model.Matrix;
import com.example.service.MatrixMathematics;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

public class MatrixSteps {

    private double det;
    private Matrix mat;

    private Matrix transposeMatrix;
    private Matrix cofactorMatrix;
    private Matrix inverseMatrix;

    // Initialize matrix
    @Given("I have A Matrix")
    public void iHaveAMatrix() {
        mat = new Matrix();

        det = 0.0;
        transposeMatrix = null;
        cofactorMatrix = null;
        inverseMatrix = null;
    }

    // Convert DataTable into Matrix
    private Matrix readMatrix(DataTable table) {

        List<List<String>> rows = table.asLists(String.class);

        int numberOfRows = rows.size() - 1;
        int numberOfColumns = rows.get(0).size();

        double[][] data =
                new double[numberOfRows][numberOfColumns];

        for (int i = 1; i < rows.size(); i++) {

            if (rows.get(i).size() != numberOfColumns) {
                throw new IllegalArgumentException(
                        "Inconsistent number of columns"
                );
            }

            for (int j = 0; j < numberOfColumns; j++) {
                data[i - 1][j] =
                        Double.parseDouble(rows.get(i).get(j));
            }
        }

        Matrix matrix = new Matrix();
        matrix.setData(data);

        return matrix;
    }

    // Compare two matrices
    private void assertMatrixEquals(
            Matrix expected,
            Matrix actual) {

        assertNotNull("Actual matrix is null", actual);

        assertEquals(
                expected.getNrows(),
                actual.getNrows()
        );

        assertEquals(
                expected.getNcols(),
                actual.getNcols()
        );

        for (int i = 0; i < expected.getNrows(); i++) {

            assertArrayEquals(
                    expected.getData()[i],
                    actual.getData()[i],
                    0.000000001
            );
        }
    }

    // =====================================
    // DETERMINANT - DEV 1
    // =====================================

    @When("I compute determinant of")
    public void iComputeDeterminantOf(DataTable table)
            throws NoSquareException {

        mat = readMatrix(table);

        det = MatrixMathematics.determinant(mat);
    }

    @Then("The result of determinant is {double}")
    public void iFindAsDeterminantResult(double expected) {

        assertEquals(expected, det, 0.000000001);
    }

    // =====================================
    // TRANSPOSE - DEV 1
    // =====================================

    @When("I compute transpose of")
    public void iComputeTransposeOf(DataTable table) {

        mat = readMatrix(table);

        transposeMatrix = MatrixMathematics.transpose(mat);
    }

    @Then("The result of transpose is")
    public void iFindAsTransposeResult(DataTable table) {

        Matrix expected = readMatrix(table);

        assertMatrixEquals(expected, transposeMatrix);
    }

    // =====================================
    // COFACTOR - DEV 2
    // =====================================

    @When("I compute cofactor of")
    public void iComputeCofactorOf(DataTable table)
            throws NoSquareException {

        mat = readMatrix(table);

        cofactorMatrix = MatrixMathematics.cofactor(mat);
    }

    @Then("The result of cofactor is")
    public void iFindAsCofactorResult(DataTable table) {

        Matrix expected = readMatrix(table);

        assertMatrixEquals(expected, cofactorMatrix);
    }

    // =====================================
    // INVERSE - DEV 2
    // =====================================

    @When("I compute inverse of")
    public void iComputeInverseOf(DataTable table)
            throws NoSquareException {

        mat = readMatrix(table);

        inverseMatrix = MatrixMathematics.inverse(mat);
    }

    @Then("The result of inverse is")
    public void iFindAsInverseResult(DataTable table) {

        Matrix expected = readMatrix(table);

        assertMatrixEquals(expected, inverseMatrix);
    }
}
