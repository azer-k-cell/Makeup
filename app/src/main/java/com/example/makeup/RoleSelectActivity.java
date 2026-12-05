package com.example.makeup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class RoleSelectActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_select);

        View btnVolunteer = findViewById(R.id.btnVolunteer);
        View btnCoordinator = findViewById(R.id.btnCoordinator);
        View btnSuperCoordinator = findViewById(R.id.btnSuperCoordinator);

        btnVolunteer.setOnClickListener(v -> openLogin("Volunteer"));
        btnCoordinator.setOnClickListener(v -> openLogin("Coordinator"));
        btnSuperCoordinator.setOnClickListener(v -> openLogin("Super coordinator"));
    }

    private void openLogin(String role) {
        Intent intent = new Intent(RoleSelectActivity.this, LoginActivity.class);
        intent.putExtra("EXTRA_ROLE", role);
        startActivity(intent);
    }
}
