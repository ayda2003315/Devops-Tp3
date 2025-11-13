package com.eniso.hello_world.service;

import com.eniso.hello_world.enumeration.MathematicalOperations;

/**
 * Service fournissant les opérations mathématiques de base.
 * <p>
 * Cette classe n'est pas destinée à être étendue.
 * Elle offre des méthodes pour addition, soustraction, multiplication, division
 * ainsi qu'une méthode pour exécuter l'opération sélectionnée.
 * </p>
 *
 * @author Houssem
 */
public final class CalculatorService {

    /** Variable interne d'exemple (non utilisée actuellement). */
    private int x;

    /**
     * Additionne deux nombres.
     *
     * @param a premier nombre
     * @param b deuxième nombre
     * @return le résultat sous forme de chaîne
     */
    public String addition(final float a, final float b) {
        return Float.toString(a + b);
    }

    /**
     * Soustrait le deuxième nombre du premier.
     *
     * @param a premier nombre
     * @param b deuxième nombre
     * @return le résultat sous forme de chaîne
     */
    public String substraction(final float a, final float b) {
        return Float.toString(a - b);
    }

    /**
     * Multiplie deux nombres.
     *
     * @param a premier nombre
     * @param b deuxième nombre
     * @return le résultat sous forme de chaîne
     */
    public String multiplication(final float a, final float b) {
        return Float.toString(a * b);
    }

    /**
     * Divise le premier nombre par le deuxième.
     *
     * @param a numérateur
     * @param b dénominateur
     * @return le résultat sous forme de chaîne ou un message d'erreur si b = 0
     */
    public String division(final float a, final float b) {
        if (b == 0) {
            return "ERROR: Division by zero";
        }
        return Float.toString(a / b);
    }

    /**
     * Retourne le résultat de l'opération sélectionnée.
     *
     * @param a premier nombre
     * @param b deuxième nombre
     * @param operation type de l'opération à effectuer
     * @return résultat sous forme de chaîne ou message d'erreur
     */
    public String result(final float a, final float b,
                         final MathematicalOperations operation) {
        try {
            switch (operation) {
                case ADDITION:
                    return addition(a, b);
                case SUBTRACTION:
                    return substraction(a, b);
                case MULTIPLICATION:
                    return multiplication(a, b);
                case DIVISION:
                    return division(a, b);
                default:
                    return "ERROR OPERATOR";
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
    }
}


