package com.eniso.hello_world.enumeration;

/**
 * Enum représentant les différentes opérations mathématiques possibles.
 * Chaque opération possède un libellé descriptif.
 *
 * @author Houssem
 */
public enum MathematicalOperations {

    /** Opération d'addition. */
    ADDITION("Addition"),

    /** Opération de soustraction. */
    SUBTRACTION("Subtraction"),

    /** Opération de multiplication. */
    MULTIPLICATION("Multiplication"),

    /** Opération de division. */
    DIVISION("Division");

    /** Libellé de l'opération mathématique. */
    private final String label;

    /**
     * Constructeur de l'énumération.
     *
     * @param labelParam le libellé associé à l'opération
     */
    MathematicalOperations(final String labelParam) {
        this.label = labelParam;
    }

    /**
     * Retourne le libellé de l'opération mathématique.
     *
     * @return le libellé correspondant
     */
    public String getLabel() {
        return label;
    }
}
