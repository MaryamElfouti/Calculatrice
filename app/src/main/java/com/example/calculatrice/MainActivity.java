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
public class MainActivity extends AppCompatActivity {

    TextView resultat;
    boolean resultatAffiche = false;

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ImageButton buttonDrawer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_main);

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

        // Navigation Drawer
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_calculator) {
                // Nous sommes déjà dans la calculatrice
            } else if (id == R.id.nav_home) {
                Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_dictionary) {
                Toast.makeText(this, "Dictionary", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_chat) {
                Toast.makeText(this, "Chat", Toast.LENGTH_SHORT).show();
            } else if (id == R.id.nav_login) {
                Intent intent = new Intent(MainActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else if (id == R.id.nav_share) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(
                        Intent.EXTRA_TEXT,
                        "Découvrez mon application !"
                );
                startActivity(Intent.createChooser(shareIntent, "Share"));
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

        // Calculatrice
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
        });

        Button boutonEffacerDernier = findViewById(R.id.button4);
        boutonEffacerDernier.setOnClickListener(v -> {
            String texte = resultat.getText().toString();
            if (!texte.isEmpty()) {
                resultat.setText(
                        texte.substring(0, texte.length() - 1)
                );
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

        Button boutonPourcentage = findViewById(R.id.button7);
        boutonPourcentage.setOnClickListener(v -> pourcentage());

        Button changerSigne = findViewById(R.id.button21);
        changerSigne.setOnClickListener(v -> changerSigne());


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
            String processed = texte.replace('×', '*').replace('÷', '/');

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

    private void pourcentage() {
        String texte = resultat.getText().toString();

        if (!texte.isEmpty()) {
            try {
                double nombre = Double.parseDouble(texte);
                nombre = nombre / 100;
                resultat.setText(String.valueOf(nombre));
                resultatAffiche = true;
            } catch (NumberFormatException e) {
                resultat.setText("Erreur");
                resultatAffiche = true;
            }
        }
    }

    private void changerSigne() {
        String texte = resultat.getText().toString();

        if (!texte.isEmpty()) {
            try {
                double nombre = Double.parseDouble(texte);
                nombre = nombre * (-1);
                resultat.setText(String.valueOf(nombre));
                resultatAffiche = true;
            } catch (NumberFormatException e) {
                resultat.setText("Erreur");
                resultatAffiche = true;
            }
        }
    }

    // Ancienne Options Menu : Standard / Scientific
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.calc_standard) {
            return true;

        } else if (id == R.id.calc_scientifique) {

            Intent intent = new Intent(
                    MainActivity.this,
                    ScientificActivity.class
            );

            startActivity(intent);
            finish();
            return true;
        }
        else if (id == R.id.devise) {

            Intent intent = new Intent(
                    MainActivity.this,
                    DeviseActivity.class
            );

            startActivity(intent);
            finish();
            return true;
        }


        return super.onOptionsItemSelected(item);
    }
}