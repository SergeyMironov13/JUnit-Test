import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Сложение")
    void givenNumbers_whenPlus_thenSum() {
        int a = 5;
        int b = 3;

        int result = calculator.plus.apply(a, b);

        assertThat(result).isEqualTo(8);
    }

    @Test
    @DisplayName("Вычитание")
    void givenNumbers_whenMinus_thenSum() {
        int a = 5;
        int b = 3;

        int result = calculator.minus.apply(a, b);

        assertThat(result).isEqualTo(2);
    }

    @Test
    @DisplayName("деление на ноль(исключение)")
    void givenNumberZero_whenDevide_thenException() {
        int a = 5;
        int b = 0;

        assertThatThrownBy(() -> calculator.devide.apply(a, b))
                .isInstanceOf(ArithmeticException.class)
                .hasMessage("Деление на ноль!");
    }

    @ParameterizedTest(name = "{0} + {1} = {2}")
    @CsvSource({
            "5, 3, 8",
            "10, -5, 5",
            "0, 0, 0",
            "-1, -1, -2",
            "100, 200, 300",
    })
    @DisplayName("Параметризованный тест сложения")
    void plus_VariousNumbers_ReturnSum(int a, int b, int expected) {
        int result = calculator.plus.apply(a, b);
        assertThat(result).isEqualTo(expected);
    }

}
