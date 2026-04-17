import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.Test;

import com.iterasys.Main;

public class TesteAreas {

    @Test
    public void testeQuadrado() {
        // Configura
        int num1 = 5;

        //Dados de saida
        int resultadoEsperado = 25;

        // Executa
        int resultadoAtual = Main.quadrado(num1);

        // Valida
        assertEquals(resultadoEsperado, resultadoAtual);
    }

    @Test
    public void testeRetangulo() {
        // Configura
        int num1 = 10;
        int num2 = 5;

        //Dados de saida
        int resultadoEsperado = 50;

        // Executa
        int resultadoAtual = Main.retangulo(num1, num2);

        // Valida
        assertEquals(resultadoEsperado, resultadoAtual);
    }

    @Test
    public void testeCirculo() {
        // Configura
        double num1 = 5;

        //Dados de saida
        double resultadoEsperado = 78.5;

        // Executa
        double resultadoAtual = Main.circulo(num1);

        // Valida
        assertEquals(resultadoEsperado, resultadoAtual);
    }

    @Test
    public void testeTriangulo() {
        // Configura
        double num1 = 10;
        double num2 = 6;

        //Dados de saida
        double resultadoEsperado = 30;

        // Executa
        double resultadoAtual = Main.triangulo(num1, num2);

        // Valida
        assertEquals(resultadoEsperado, resultadoAtual);
    }
// DDT: Data Driven Testing -- Teste direcionado a dados

    @ParameterizedTest
    @CsvSource(value = {
            "8, 4, 32",
            "12, 9, 108",
            "6, 3, 18",
            "7, 4, 28",
            "11, 8, 88"
    }, delimiter = ',')

    public void testeRetannguloDDT(int num1, int num2, int resultadoEsperado) {

        // Executa
        int resultadoAtual = Main.retangulo(num1, num2);

        // Valida
        assertEquals(resultadoEsperado, resultadoAtual);
    }
    //DDT - CSV
    @ParameterizedTest
    @CsvFileSource(resources = "csv/triangulo.csv", numLinesToSkip = 1, delimiter = ',')
    public void testeTrianguloCSV(double num1, double num2, double resultadoEsperado) {

        // Executa
        double resultadoAtual = Main.triangulo(num1, num2);

        // Valida
        assertEquals(resultadoEsperado, resultadoAtual);
    }
}
