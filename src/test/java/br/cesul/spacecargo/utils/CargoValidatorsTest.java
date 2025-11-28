package br.cesul.spacecargo.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CargoValidatorsTest {

    /**
     * Implemente o teste para validDestination(String input)
     * Regra: Deve retornar true apenas se o input não for nulo e tiver >= 3 caracteres.
     * Casos de teste sugeridos no CsvSource:
     * - Válidos: "Mars", "Moon"
     * - Inválidos: "Io" (curto), "" (vazio), "  " (espaços), null
     */
    @ParameterizedTest
    @DisplayName("validDestination deve validar tamanho mínimo de 3 caracteres")
    @CsvSource(value = {
            "'', false",
            "' ', false",
            "null, false",
            "'fl', false",
            "'tru', true",
            "'Conte', true",
    }, nullValues = {"null"})
    void validDestination_tests(String input, boolean expected) {
        boolean result = CargoValidators.validDestination(input);
        assertEquals(expected, result);
    }

    /**
     * Implemente o teste para validWeight(double input)
     * Regra: Deve retornar true se o peso estiver entre 0.1 e 1000.0.
     * Casos sugeridos:
     * - Limites: 0.1, 1000.0
     * - Válido: 500.0
     * - Inválidos: 0.0, 1000.1, -1.0
     */
    @ParameterizedTest
    @DisplayName("validWeight deve validar intervalo entre 0.1 e 1000.0")
    @CsvSource({
            "-1, false",
            "1000.1, false",
            "0, false",
            "0.1, true",
            "1000, true",
    })
    void validWeight_tests(double input, boolean expected) {
        // Chame CargoValidators.validWeight(input) e faça o assert
        boolean result = CargoValidators.validWeight(input);
        assertEquals(expected, result);
    }
}