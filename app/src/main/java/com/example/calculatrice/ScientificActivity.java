package com.example.calculatrice;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

@SuppressLint({"SetTextI18n", "HardcodedText"})
public class ScientificActivity extends AppCompatActivity {

    TextView resultat;
    boolean resultatAffiche = false;
    boolean erreurAffichee = false;
    boolean modeRadians = true;

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ImageButton buttonDrawer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_scientific);

        // Toolbar et Drawer
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        buttonDrawer = findViewById(R.id.buttonDrawer);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        buttonDrawer.setOnClickListener(v -> {
            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_calculator) {
                Intent intent = new Intent(
                        ScientificActivity.this,
                        MainActivity.class
                );
                startActivity(intent);
                finish();

            } else if (id == R.id.nav_home) {
                Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_dictionary) {
                Toast.makeText(this, "Dictionary", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_chat) {
                Toast.makeText(this, "Chat", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_login) {
                Intent intent = new Intent(
                        ScientificActivity.this,
                        LoginActivity.class
                );
                startActivity(intent);
                finish();

            } else if (id == R.id.nav_share) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(
                        Intent.EXTRA_TEXT,
                        "Découvrez mon application !"
                );
                startActivity(
                        Intent.createChooser(shareIntent, "Share")
                );

            } else if (id == R.id.nav_rate) {
                Toast.makeText(
                        this,
                        "Merci pour votre intérêt !",
                        Toast.LENGTH_SHORT
                ).show();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        resultat = findViewById(R.id.resultatOperation);

        Button bouton7 = findViewById(R.id.button9);
        bouton7.setOnClickListener(v -> afficherChiffre("7"));

        Button bouton8 = findViewById(R.id.button10);
        bouton8.setOnClickListener(v -> afficherChiffre("8"));

        Button boutton9 = findViewById(R.id.button11);
        boutton9.setOnClickListener(v -> afficherChiffre("9"));

        Button boutton4 = findViewById(R.id.button13);
        boutton4.setOnClickListener(v -> afficherChiffre("4"));

        Button boutton5 = findViewById(R.id.button14);
        boutton5.setOnClickListener(v -> afficherChiffre("5"));

        Button boutton6 = findViewById(R.id.button15);
        boutton6.setOnClickListener(v -> afficherChiffre("6"));

        Button boutton1 = findViewById(R.id.button17);
        boutton1.setOnClickListener(v -> afficherChiffre("1"));

        Button boutton2 = findViewById(R.id.button18);
        boutton2.setOnClickListener(v -> afficherChiffre("2"));

        Button boutton3 = findViewById(R.id.button19);
        boutton3.setOnClickListener(v -> afficherChiffre("3"));

        Button boutton0 = findViewById(R.id.button22);
        boutton0.setOnClickListener(v -> afficherChiffre("0"));

        Button boutonC = findViewById(R.id.button5);
        boutonC.setOnClickListener(v -> {
            resultat.setText("");
            resultatAffiche = false;
            erreurAffichee = false;
        });

        Button boutonEffacerDernier = findViewById(R.id.button33);
        boutonEffacerDernier.setOnClickListener(v -> {
            if (erreurAffichee) {
                resultat.setText("");
                erreurAffichee = false;
                resultatAffiche = false;
                return;
            }

            String texte = resultat.getText().toString();

            if (!texte.isEmpty()) {
                resultat.setText(
                        texte.substring(0, texte.length() - 1)
                );
                resultatAffiche = false;
            }
        });

        Button boutonPlus = findViewById(R.id.button20);
        boutonPlus.setOnClickListener(v -> choisirOperation("+"));

        Button boutonMoins = findViewById(R.id.button16);
        boutonMoins.setOnClickListener(v -> choisirOperation("-"));

        Button boutonMultiplication = findViewById(R.id.button12);
        boutonMultiplication.setOnClickListener(v -> choisirOperation("×"));

        Button boutonDivision = findViewById(R.id.button8);
        boutonDivision.setOnClickListener(v -> choisirOperation("÷"));

        Button boutonEgal = findViewById(R.id.button24);
        boutonEgal.setOnClickListener(v -> calculerResultat());

        Button boutonPoint = findViewById(R.id.button23);
        boutonPoint.setOnClickListener(v -> ajouterPoint());

        Button boutonParentheses = findViewById(R.id.button6);
        boutonParentheses.setOnClickListener(v -> ajouterParenthese());

        Button boutonExpo = findViewById(R.id.button);
        boutonExpo.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("e^");
        });

        Button boutonCarre = findViewById(R.id.button2);
        boutonCarre.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("^2");
        });

        Button boutonPourcentage = findViewById(R.id.button7);
        boutonPourcentage.setOnClickListener(v -> pourcentage());

        Button changerSigne = findViewById(R.id.button21);
        changerSigne.setOnClickListener(v -> changerSigne());

        Button boutonPuissance = findViewById(R.id.button25);
        boutonPuissance.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("^");
        });

        Button boutonSin = findViewById(R.id.button26);
        boutonSin.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("sin(");
        });

        Button boutonCos = findViewById(R.id.button27);
        boutonCos.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("cos(");
        });

        Button boutonTan = findViewById(R.id.button28);
        boutonTan.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("tan(");
        });

        Button boutonFactoriel = findViewById(R.id.button3);
        boutonFactoriel.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("!");
        });

        Button boutonPi = findViewById(R.id.button29);
        boutonPi.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("π");
        });

        Button boutonRad = findViewById(R.id.button30);
        boutonRad.setText("RAD");

        boutonRad.setOnClickListener(v -> {
            modeRadians = !modeRadians;
            boutonRad.setText(modeRadians ? "RAD" : "DEG");
        });

        Button boutonValeurAbsolue = findViewById(R.id.button31);
        boutonValeurAbsolue.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("abs(");
        });

        Button boutonInverse = findViewById(R.id.button32);
        boutonInverse.setOnClickListener(v -> {
            commencerOperationScientifique();
            resultat.append("1/");
        });


    }

    private void verifierErreur() {
        if (erreurAffichee) {
            resultat.setText("");
            erreurAffichee = false;
            resultatAffiche = false;
        }
    }

    public void afficherChiffre(String chiffre) {
        verifierErreur();

        if (resultatAffiche) {
            resultat.setText("");
            resultatAffiche = false;
        }

        resultat.append(chiffre);
    }

    private void commencerOperationScientifique() {
        verifierErreur();

        if (resultatAffiche) {
            resultat.setText("");
            resultatAffiche = false;
        }
    }

    public void choisirOperation(String op) {
        verifierErreur();

        String texte = resultat.getText().toString();

        if (texte.isEmpty()) {
            if (op.equals("-")) {
                resultat.append("-");
            }
            return;
        }

        resultatAffiche = false;
        resultat.append(op);
    }

    public void calculerResultat() {
        if (erreurAffichee) {
            resultat.setText("");
            erreurAffichee = false;
            resultatAffiche = false;
            return;
        }

        String texte = resultat.getText().toString();

        if (texte.isEmpty()) {
            return;
        }

        try {
            String processed = texte
                    .replace('×', '*')
                    .replace('÷', '/');

            ExpressionParser parser =
                    new ExpressionParser(processed, modeRadians);

            double valeur = parser.calculer();

            if (Double.isInfinite(valeur) || Double.isNaN(valeur)) {
                throw new ArithmeticException("Résultat invalide");
            }

            if (valeur == (long) valeur) {
                resultat.setText(String.valueOf((long) valeur));
            } else {
                resultat.setText(String.valueOf(valeur));
            }

            resultatAffiche = true;
            erreurAffichee = false;

        } catch (Exception e) {
            resultat.setText("Erreur");
            resultatAffiche = true;
            erreurAffichee = true;
        }
    }

    public void ajouterPoint() {
        verifierErreur();

        String texte = resultat.getText().toString();

        if (resultatAffiche) {
            resultat.setText("0.");
            resultatAffiche = false;
            return;
        }

        if (texte.isEmpty()) {
            resultat.setText("0.");
            return;
        }

        char dernier = texte.charAt(texte.length() - 1);

        if (dernier == '+' || dernier == '-'
                || dernier == '×' || dernier == '÷'
                || dernier == '(' || dernier == '^') {
            resultat.append("0.");
            return;
        }

        int debut = texte.length() - 1;

        for (; debut >= 0; debut--) {
            char c = texte.charAt(debut);

            if (c == '+' || c == '-' || c == '×'
                    || c == '÷' || c == '(' || c == ')'
                    || c == '^' || c == '!') {
                break;
            }
        }

        String nombre = texte.substring(debut + 1);

        if (!nombre.contains(".")) {
            resultat.append(".");
        }
    }

    public void ajouterParenthese() {
        verifierErreur();

        String texte = resultat.getText().toString();

        if (resultatAffiche) {
            resultat.setText("");
            resultatAffiche = false;
            texte = "";
        }

        int ouvertes = 0;
        int fermees = 0;

        for (int i = 0; i < texte.length(); i++) {
            if (texte.charAt(i) == '(') {
                ouvertes++;
            } else if (texte.charAt(i) == ')') {
                fermees++;
            }
        }

        if (texte.isEmpty()) {
            resultat.setText("(");
            return;
        }

        char dernier = texte.charAt(texte.length() - 1);

        if (ouvertes > fermees
                && (Character.isDigit(dernier) || dernier == ')')) {
            resultat.append(")");
        } else if (dernier == '+' || dernier == '-'
                || dernier == '×' || dernier == '÷'
                || dernier == '(') {
            resultat.append("(");
        } else if (Character.isDigit(dernier) || dernier == '.') {
            resultat.append("×(");
        } else {
            resultat.append("(");
        }
    }

    private void pourcentage() {
        verifierErreur();

        String texte = resultat.getText().toString();

        if (!texte.isEmpty()) {
            try {
                double nombre = Double.parseDouble(texte);
                nombre = nombre / 100;

                resultat.setText(String.valueOf(nombre));
                resultatAffiche = true;

            } catch (Exception e) {
                resultat.setText("Erreur");
                resultatAffiche = true;
                erreurAffichee = true;
            }
        }
    }

    private void changerSigne() {
        verifierErreur();

        String texte = resultat.getText().toString();

        if (!texte.isEmpty()) {
            try {
                double nombre = Double.parseDouble(texte);
                nombre = nombre * (-1);

                resultat.setText(String.valueOf(nombre));
                resultatAffiche = true;

            } catch (Exception e) {
                resultat.setText("Erreur");
                resultatAffiche = true;
                erreurAffichee = true;
            }
        }
    }

    static class ExpressionParser {

        private final String texte;
        private final boolean modeRadians;
        private int position = 0;

        public ExpressionParser(String texte, boolean modeRadians) {
            this.texte = texte.replace(" ", "");
            this.modeRadians = modeRadians;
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
            double valeur = unaire();

            while (position < texte.length()) {
                char op = texte.charAt(position);

                if (op == '*') {
                    position++;
                    valeur *= unaire();
                } else if (op == '/') {
                    position++;

                    double nombre = unaire();

                    if (nombre == 0) {
                        throw new ArithmeticException("Division par zéro");
                    }

                    valeur /= nombre;
                } else {
                    break;
                }
            }

            return valeur;
        }

        private double unaire() {
            if (position < texte.length()
                    && texte.charAt(position) == '-') {
                position++;
                return -unaire();
            }

            if (position < texte.length()
                    && texte.charAt(position) == '+') {
                position++;
                return unaire();
            }

            return puissance();
        }

        private double puissance() {
            double valeur = postfixe();

            if (position < texte.length()
                    && texte.charAt(position) == '^') {
                position++;
                double exposant = unaire();
                valeur = Math.pow(valeur, exposant);
            }

            return valeur;
        }

        private double postfixe() {
            double valeur = primaire();

            while (position < texte.length()
                    && texte.charAt(position) == '!') {
                position++;
                valeur = factorielle(valeur);
            }

            return valeur;
        }

        private double convertirAngle(double angle) {
            return modeRadians ? angle : Math.toRadians(angle);
        }

        private double primaire() {

            if (texte.startsWith("abs(", position)) {
                position += 4;
                double valeur = expression();
                fermerParentheseOptionnelle();
                return Math.abs(valeur);
            }

            if (texte.startsWith("sin(", position)) {
                position += 4;
                double angle = expression();
                fermerParentheseOptionnelle();
                return Math.sin(convertirAngle(angle));
            }

            if (texte.startsWith("cos(", position)) {
                position += 4;
                double angle = expression();
                fermerParentheseOptionnelle();
                return Math.cos(convertirAngle(angle));
            }

            if (texte.startsWith("tan(", position)) {
                position += 4;
                double angle = expression();
                fermerParentheseOptionnelle();

                double angleConverti = convertirAngle(angle);

                if (Math.abs(Math.cos(angleConverti)) < 1e-10) {
                    throw new RuntimeException("Tangente non définie");
                }

                return Math.tan(angleConverti);
            }

            if (position < texte.length()
                    && (texte.charAt(position) == 'π'
                    || texte.startsWith("pi", position))) {

                if (texte.charAt(position) == 'π') {
                    position++;
                } else {
                    position += 2;
                }

                return Math.PI;
            }

            if (position < texte.length()
                    && texte.charAt(position) == 'e') {

                position++;

                if (position >= texte.length()
                        || texte.charAt(position) != '^') {
                    throw new RuntimeException("Expression invalide");
                }

                position++;
                return Math.exp(unaire());
            }

            if (position < texte.length()
                    && texte.charAt(position) == '(') {

                position++;
                double valeur = expression();
                verifierParenthese();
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

        private void fermerParentheseOptionnelle() {
            if (position < texte.length()
                    && texte.charAt(position) == ')') {
                position++;
            }
        }

        private void verifierParenthese() {
            if (position >= texte.length()
                    || texte.charAt(position) != ')') {
                throw new RuntimeException("Parenthèse manquante");
            }

            position++;
        }

        private double factorielle(double n) {
            if (n < 0 || n != Math.floor(n) || n > 170) {
                throw new RuntimeException("Factorielle invalide");
            }

            double resultat = 1;

            for (int i = 1; i <= (int) n; i++) {
                resultat *= i;
            }

            return resultat;
        }
    }

    // Options Menu Standard / Scientific
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.calc_standard) {
            Intent intent = new Intent(
                    ScientificActivity.this,
                    MainActivity.class
            );
            startActivity(intent);
            finish();
            return true;

        } else if (id == R.id.calc_scientifique) {
            return true;
        }
         else if (id == R.id.devise) {
            Intent intent = new Intent(
                    ScientificActivity.this,
                    DeviseActivity.class
            );
            startActivity(intent);
            finish();
            return true;

        }

        return super.onOptionsItemSelected(item);
    }
}