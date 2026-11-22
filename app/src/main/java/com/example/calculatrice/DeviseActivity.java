
package com.example.calculatrice;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.Locale;

public class DeviseActivity extends AppCompatActivity {

    EditText montant;
    Spinner deviseDepart, deviseArrivee;
    Button boutonConvertir;
    TextView resultat;

    String[] devises = {
            "MAD", "EUR", "USD", "GBP",
            "CAD", "CHF", "SAR", "AED"
    };

    // Nombre de MAD pour une unité de devise
    double[] taux = {
            1.0, 10.5, 9.5, 12.5,
            7.0, 11.8, 2.53, 2.59
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_devise);

        // Toolbar et Menu
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Devise");

        // Récupération des éléments
        montant = findViewById(R.id.montant);
        deviseDepart = findViewById(R.id.deviseDepart);
        deviseArrivee = findViewById(R.id.deviseArrivee);
        boutonConvertir = findViewById(R.id.boutonConvertir);
        resultat = findViewById(R.id.resultatConversion);

        // Création de l'adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                devises
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        deviseDepart.setAdapter(adapter);
        deviseArrivee.setAdapter(adapter);

        deviseArrivee.setSelection(1);

        // Bouton Convertir
        boutonConvertir.setOnClickListener(v -> {

            String valeur = montant.getText().toString().trim();

            if (valeur.isEmpty()) {
                Toast.makeText(
                        this,
                        "Veuillez saisir un montant",
                        Toast.LENGTH_SHORT
                ).show();
                return;
            }

            try {
                double somme = Double.parseDouble(
                        valeur.replace(',', '.')
                );

                if (somme < 0) {
                    Toast.makeText(
                            this,
                            "Montant invalide",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }

                int depart =
                        deviseDepart.getSelectedItemPosition();

                int arrivee =
                        deviseArrivee.getSelectedItemPosition();

                double montantEnMAD = somme * taux[depart];

                double conversion =
                        montantEnMAD / taux[arrivee];

                resultat.setText(String.format(
                        Locale.getDefault(),
                        "%.2f %s = %.2f %s",
                        somme,
                        devises[depart],
                        conversion,
                        devises[arrivee]
                ));

            } catch (NumberFormatException e) {
                Toast.makeText(
                        this,
                        "Montant invalide",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }

    // Afficher le même Menu que MainActivity
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    // Navigation entre les activités
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.calc_standard) {

            Intent intent = new Intent(
                    DeviseActivity.this,
                    MainActivity.class
            );

            startActivity(intent);
            finish();
            return true;

        } else if (id == R.id.calc_scientifique) {

            Intent intent = new Intent(
                    DeviseActivity.this,
                    ScientificActivity.class
            );

            startActivity(intent);
            finish();
            return true;

        } else if (id == R.id.devise) {

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
