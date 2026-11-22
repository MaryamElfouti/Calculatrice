package com.example.calculatrice;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

@SuppressWarnings("deprecation")
public class CalculatorFragment extends Fragment {

    TextView resultat;
    boolean resultatAffiche = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_calculator,
                container,
                false
        );

        resultat = view.findViewById(R.id.resultatOperation);

        Button bouton7 = view.findViewById(R.id.button9);
        bouton7.setOnClickListener(v -> afficherChiffre("7"));

        Button bouton8 = view.findViewById(R.id.button10);
        bouton8.setOnClickListener(v -> afficherChiffre("8"));

        Button boutton9 = view.findViewById(R.id.button11);
        boutton9.setOnClickListener(v -> afficherChiffre("9"));

        Button boutton4 = view.findViewById(R.id.button13);
        boutton4.setOnClickListener(v -> afficherChiffre("4"));

        Button boutton5 = view.findViewById(R.id.button14);
        boutton5.setOnClickListener(v -> afficherChiffre("5"));

        Button boutton6 = view.findViewById(R.id.button15);
        boutton6.setOnClickListener(v -> afficherChiffre("6"));

        Button boutton1 = view.findViewById(R.id.button17);
        boutton1.setOnClickListener(v -> afficherChiffre("1"));

        Button boutton2 = view.findViewById(R.id.button18);
        boutton2.setOnClickListener(v -> afficherChiffre("2"));

        Button boutton3 = view.findViewById(R.id.button19);
        boutton3.setOnClickListener(v -> afficherChiffre("3"));

        Button boutton0 = view.findViewById(R.id.button22);
        boutton0.setOnClickListener(v -> afficherChiffre("0"));

        Button boutonC = view.findViewById(R.id.button5);
        boutonC.setOnClickListener(v -> {
            resultat.setText("");
            resultatAffiche = false;
        });

        Button boutonEffacerDernier = view.findViewById(R.id.button4);
        boutonEffacerDernier.setOnClickListener(v -> {
            String texte = resultat.getText().toString();

            if (!texte.isEmpty()) {
                resultat.setText(
                        texte.substring(0, texte.length() - 1)
                );
            }
        });

        Button boutonPlus = view.findViewById(R.id.button20);
        boutonPlus.setOnClickListener(v -> choisirOperation("+"));

        Button boutonMoins = view.findViewById(R.id.button16);
        boutonMoins.setOnClickListener(v -> choisirOperation("-"));

        Button boutonMultiplication = view.findViewById(R.id.button12);
        boutonMultiplication.setOnClickListener(v -> choisirOperation("×"));

        Button boutonDivision = view.findViewById(R.id.button8);
        boutonDivision.setOnClickListener(v -> choisirOperation("÷"));

        Button boutonEgal = view.findViewById(R.id.button24);
        boutonEgal.setOnClickListener(v -> calculerResultat());

        Button boutonPoint = view.findViewById(R.id.button23);
        boutonPoint.setOnClickListener(v -> ajouterPoint());

        Button boutonParentheses = view.findViewById(R.id.button6);
        boutonParentheses.setOnClickListener(v -> ajouterParenthese());

        Button boutonPourcentage = view.findViewById(R.id.button7);
        boutonPourcentage.setOnClickListener(v -> pourcentage());

        Button changerSigne = view.findViewById(R.id.button21);
        changerSigne.setOnClickListener(v -> changerSigne());

        return view;
    }

    public void afficherChiffre(String chiffre) {
        if (resultatAffiche) {
            resultat.setText("");
            resultatAffiche = false;
        }

        resultat.append(chiffre);
    }

    public void choisirOperation(String op) {
        String texte = resultat.getText().toString();

        if (texte.isEmpty()) {
            return;
        }

        resultat.setText(texte + op);
    }

    public void calculerResultat() {
        String texte = resultat.getText().toString();

        try {
            String processed = texte.replace('×', '*')
                    .replace('÷', '/');

            ExpressionParser parser = new ExpressionParser(processed);
            double valeur = parser.calculer();

            if (Double.isInfinite(valeur) || Double.isNaN(valeur)) {
                resultat.setText("Erreur");

            } else if (valeur == (long) valeur) {
                resultat.setText(String.valueOf((long) valeur));

            } else {
                resultat.setText(String.valueOf(valeur));
            }

            resultatAffiche = true;

        } catch (Exception e) {
            resultat.setText("Erreur");
            resultatAffiche = true;
        }
    }

    public void ajouterPoint() {
        String texte = resultat.getText().toString();

        if (texte.isEmpty()) {
            resultat.setText("0.");
            return;
        }

        char dernier = texte.charAt(texte.length() - 1);

        if (dernier == '+' || dernier == '-'
                || dernier == '×' || dernier == '÷'
                || dernier == '(') {
            resultat.setText(texte + "0.");
            return;
        }

        int debut = texte.length() - 1;

        for (; debut >= 0; debut--) {
            char c = texte.charAt(debut);

            if (c == '+' || c == '-' || c == '×'
                    || c == '÷' || c == '(' || c == ')') {
                break;
            }
        }

        String nombre = texte.substring(debut + 1);

        if (!nombre.contains(".")) {
            resultat.setText(texte + ".");
        }
    }

    public void ajouterParenthese() {
        String texte = resultat.getText().toString();

        int ouvertes = 0;
        int fermees = 0;

        int i = 0;

        while (i < texte.length()) {
            if (texte.charAt(i) == '(') {
                ouvertes++;
            } else if (texte.charAt(i) == ')') {
                fermees++;
            }

            i++;
        }

        if (texte.isEmpty()) {
            resultat.setText("(");
            return;
        }

        char dernier = texte.charAt(texte.length() - 1);

        if (ouvertes > fermees
                && (Character.isDigit(dernier) || dernier == ')')) {

            resultat.setText(texte + ")");

        } else if (dernier == '+' || dernier == '-'
                || dernier == '×' || dernier == '÷'
                || dernier == '(') {

            resultat.setText(texte + "(");

        } else if (Character.isDigit(dernier) || dernier == '.') {

            resultat.setText(texte + "×(");

        } else {
            resultat.setText(texte + "(");
        }
    }

    private void pourcentage() {
        String texte = resultat.getText().toString();

        if (!texte.isEmpty()) {
            try {
                double nombre = Double.parseDouble(texte);
                nombre = nombre / 100;
                resultat.setText(String.valueOf(nombre));
            } catch (NumberFormatException e) {
                resultat.setText("Erreur");
            }
        }

        resultatAffiche = true;
    }

    private void changerSigne() {
        String texte = resultat.getText().toString();

        if (!texte.isEmpty()) {
            try {
                double nombre = Double.parseDouble(texte);
                nombre = nombre * (-1);
                resultat.setText(String.valueOf(nombre));
            } catch (NumberFormatException e) {
                resultat.setText("Erreur");
            }
        }

        resultatAffiche = true;
    }

    static class ExpressionParser {

        private final String texte;
        private int position = 0;

        public ExpressionParser(String texte) {
            this.texte = texte;
        }

        public double calculer() {
            double valeur = expression();

            if (position != texte.length()) {
                throw new RuntimeException("Expression invalide");
            }

            return valeur;
        }

        private double expression() {
            double valeur = terme();

            while (position < texte.length()) {
                char op = texte.charAt(position);

                if (op == '+') {
                    position++;
                    valeur += terme();

                } else if (op == '-') {
                    position++;
                    valeur -= terme();

                } else {
                    break;
                }
            }

            return valeur;
        }

        private double terme() {
            double valeur = facteur();

            while (position < texte.length()) {
                char op = texte.charAt(position);

                if (op == '*') {
                    position++;
                    valeur *= facteur();

                } else if (op == '/') {
                    position++;

                    double nombre = facteur();

                    if (nombre == 0) {
                        throw new ArithmeticException();
                    }

                    valeur /= nombre;

                } else {
                    break;
                }
            }

            return valeur;
        }

        private double facteur() {
            if (position < texte.length()
                    && texte.charAt(position) == '-') {
                position++;
                return -facteur();
            }

            if (position < texte.length()
                    && texte.charAt(position) == '(') {

                position++;

                double valeur = expression();

                if (position >= texte.length()
                        || texte.charAt(position) != ')') {
                    throw new RuntimeException("Parenthese manquante");
                }

                position++;
                return valeur;
            }

            int debut = position;

            while (position < texte.length()
                    && (Character.isDigit(texte.charAt(position))
                    || texte.charAt(position) == '.')) {
                position++;
            }

            if (debut == position) {
                throw new RuntimeException("Nombre invalide");
            }

            return Double.parseDouble(
                    texte.substring(debut, position)
            );
        }
    }
}