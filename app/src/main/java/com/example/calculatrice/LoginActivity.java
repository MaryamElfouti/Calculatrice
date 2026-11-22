package com.example.calculatrice;

import android.content.Intent;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

public class LoginActivity extends AppCompatActivity {

    EditText etLogin, etPassword;
    Button btnValider;
    View linearLayout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        linearLayout = findViewById(R.id.child1);

        ViewCompat.setOnApplyWindowInsetsListener(
                linearLayout, (v, insets) -> {
                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom);

                    return insets;
                });

        etLogin = findViewById(R.id.et_login);
        etPassword = findViewById(R.id.et_password);
        btnValider = findViewById(R.id.btn_valider);

        btnValider.setOnClickListener(v -> {

            String login = etLogin.getText().toString().trim();
            String password = etPassword.getText().toString();

            if (login.isEmpty()) {
                Toast.makeText(
                        LoginActivity.this,
                        "Veuillez remplir le login",
                        Toast.LENGTH_LONG).show();

            } else if (password.isEmpty()) {
                Toast.makeText(
                        LoginActivity.this,
                        "Veuillez remplir le mot de passe",
                        Toast.LENGTH_LONG).show();

            } else {
                Intent intent = new Intent(LoginActivity.this, MenuActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(
            @NonNull MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.calc_standard) {

            Snackbar.make(
                            linearLayout,
                            "Opération terminée",
                            Snackbar.LENGTH_LONG)
                    .setBackgroundTint(Color.BLUE)
                    .setTextColor(Color.WHITE)
                    .setAction("Annuler", view -> {
                        Snackbar.make(
                                linearLayout,
                                "Opération annulée",
                                Snackbar.LENGTH_LONG).show();
                    })
                    .show();

            return true;

        } else if (id == R.id.calc_scientifique) {

            Snackbar.make(
                    linearLayout,
                    "Calculatrice scientifique",
                    Snackbar.LENGTH_LONG).show();

            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}