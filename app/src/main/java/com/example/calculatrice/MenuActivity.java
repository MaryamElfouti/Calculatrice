package com.example.calculatrice;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MenuActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private ImageButton buttonDrawer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_menu);

        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.nav_view);
        buttonDrawer = findViewById(R.id.buttonDrawer);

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
                        MenuActivity.this,
                        MainActivity.class
                );
                startActivity(intent);

            } else if (id == R.id.nav_home) {

                Toast.makeText(this, "Home", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_dictionary) {

                Toast.makeText(this, "Dictionary", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_chat) {

                Toast.makeText(this, "Chat", Toast.LENGTH_SHORT).show();

            } else if (id == R.id.nav_login) {

                Intent intent = new Intent(
                        MenuActivity.this,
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


    }
}