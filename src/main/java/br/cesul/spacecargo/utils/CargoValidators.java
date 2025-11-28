package br.cesul.spacecargo.utils;

/**
 * Classe utilitária com funções puras de validação.
 * Implementar estas funções para passarem nos testes parametrizados (CargoValidatorsTest).
 */
public final class CargoValidators {

    private CargoValidators() {}

    /**
     * Valida se a string não é nula e não é vazia.
     * Verifique se s != null e se s.trim() não é vazio.
     */
    public static boolean notBlank(String s) {
        if (s == null || s.trim().isEmpty()) {
            return false;
        }
        return true; // RETORNO TEMPORÁRIO
    }

    /**
     * Valida o destino da carga.
     * Deve ter pelo menos 3 caracteres
     */
    public static boolean validDestination(String s) {

        if (!notBlank(s) || s.length() < 3) {
            return false;
        }
        return true; // RETORNO TEMPORÁRIO

    }

    /**
     * Valida o peso da carga.
     * Deve ser entre 0.1 e 1000.0 (inclusive).
     */
    public static boolean validWeight(double value) {
        if (value > 0 && value <= 1000) {
            return true;
        }
        return false; // RETORNO TEMPORÁRIO
    }
}