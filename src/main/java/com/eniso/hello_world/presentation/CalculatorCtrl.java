package com.eniso.hello_world.presentation;

import com.eniso.hello_world.enumeration.MathematicalOperations;
import com.eniso.hello_world.service.CalculatorService;
import javax.faces.bean.ManagedBean;

/**
 * Contrôleur de la calculatrice pour l'application JSF.
 * Cette classe gère les opérations mathématiques via CalculatorService.
 */
@ManagedBean
public final class CalculatorCtrl {

    /** Modèle de la calculatrice. */
    private final Model model = new Model();

    /** Service pour effectuer les calculs. */
    private final CalculatorService service = new CalculatorService();

    /**
     * Retourne le modèle de la calculatrice.
     *
     * @return le modèle de type {@link Model}
     */
    public Model getModel() {
        return model;
    }

    /**
     * Calcule le résultat selon les valeurs du modèle et l'opérateur choisi.
     */
    public void result() {
        model.setResult(
                service.result(model.getA(), model.getB(), model.getOperator())
        );
    }

    /**
     * Retourne la liste des opérations mathématiques disponibles.
     *
     * @return un tableau des opérations {@link MathematicalOperations}
     */
    public MathematicalOperations[] getOperations() {
        return MathematicalOperations.values();
    }

    /**
     * Classe interne représentant le modèle de la calculatrice.
     * Contient les opérandes, l'opérateur et le résultat.
     */
    public static final class Model {

        /** Premier opérande. */
        private int a;

        /** Second opérande. */
        private int b;

        /** Opération choisie. */
        private MathematicalOperations operator;

        /** Résultat du calcul. */
        private String result;

        /**
         * Retourne l'opérateur choisi.
         *
         * @return l'opérateur sélectionné
         */
        public MathematicalOperations getOperator() {
            return operator;
        }

        /**
         * Définit l'opérateur choisi.
         *
         * @param operatorValue l'opérateur à définir
         */
        public void setOperator(final MathematicalOperations operatorValue) {
            this.operator = operatorValue;
        }

        /**
         * Retourne le premier opérande.
         *
         * @return la valeur du premier opérande
         */
        public int getA() {
            return a;
        }

        /**
         * Définit le premier opérande.
         *
         * @param aValue la valeur à définir pour le premier opérande
         */
        public void setA(final int aValue) {
            this.a = aValue;
        }

        /**
         * Retourne le second opérande.
         *
         * @return la valeur du second opérande
         */
        public int getB() {
            return b;
        }

        /**
         * Définit le second opérande.
         *
         * @param bValue la valeur à définir pour le second opérande
         */
        public void setB(final int bValue) {
            this.b = bValue;
        }

        /**
         * Retourne le résultat du calcul.
         *
         * @return le résultat sous forme de chaîne
         */
        public String getResult() {
            return result;
        }

        /**
         * Définit le résultat du calcul.
         *
         * @param resultValue la valeur du résultat à définir
         */
        public void setResult(final String resultValue) {
            this.result = resultValue;
        }
    }
}

// <- ligne vide ajoutée pour corriger NewlineAtEndOfFile
