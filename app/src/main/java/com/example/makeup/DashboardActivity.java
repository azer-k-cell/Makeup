package com.example.makeup;

import android.app.Activity;
import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class DashboardActivity extends Activity {

    private boolean isCheckedIn = false;
    private String checkInTimeStr = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        String role = getIntent().getStringExtra("EXTRA_ROLE");
        if (role == null) role = "Volunteer";

        TextView tvRoleSubtitle = findViewById(R.id.tvRoleSubtitle);
        tvRoleSubtitle.setText("Role: " + role);

        // Check-in card click
        LinearLayout cardCheckIn = findViewById(R.id.cardCheckIn);
        TextView tvCheckInStatus = findViewById(R.id.tvCheckInStatus);
        cardCheckIn.setOnClickListener(v -> {
            if (!isCheckedIn) {
                isCheckedIn = true;
                checkInTimeStr = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
                tvCheckInStatus.setText("Checked in at " + checkInTimeStr + ". Tap to Check Out.");
                Toast.makeText(this, "Successfully checked in at " + checkInTimeStr, Toast.LENGTH_SHORT).show();
            } else {
                isCheckedIn = false;
                String checkOutTimeStr = new SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(new Date());
                tvCheckInStatus.setText("Checked out. Last session: " + checkInTimeStr + " - " + checkOutTimeStr);
                Toast.makeText(this, "Checked out successfully. Hours recorded.", Toast.LENGTH_SHORT).show();
            }
        });

        // Register Learners card click
        LinearLayout cardRegisterLearners = findViewById(R.id.cardRegisterLearners);
        cardRegisterLearners.setOnClickListener(v -> showRegisterLearnerDialog());

        // Session Updates card click
        LinearLayout cardSessionUpdates = findViewById(R.id.cardSessionUpdates);
        cardSessionUpdates.setOnClickListener(v -> {
            Toast.makeText(this, "Opening Session Updates & Progress Notes...", Toast.LENGTH_SHORT).show();
            showSessionUpdateDialog();
        });

        // Inbox card click
        LinearLayout cardInbox = findViewById(R.id.cardInbox);
        cardInbox.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("Inbox & Announcements")
            .setMessage("• [Coordinator] TaRL Camp orientation meeting on Friday (Cohort 1 & 2)\n• [System] Welcome to Pacemaker Hub v1.0")
            .setPositiveButton("Close", null)
            .show());

        // Profile card click
        LinearLayout cardProfile = findViewById(R.id.cardProfile);
        cardProfile.setOnClickListener(v -> {
            Toast.makeText(this, "Opening Profile & School Counts...", Toast.LENGTH_SHORT).show();
            showProfileDialog();
        });

        // AI Assistant card click
        LinearLayout cardAiAssistant = findViewById(R.id.cardAiAssistant);
        cardAiAssistant.setOnClickListener(v -> new AlertDialog.Builder(this)
            .setTitle("AI Teaching Assistant")
            .setMessage("Hello! I am your AI teaching assistant. \n\n• Weekly TaRL Plan: Generated for your learners.\n• Today's Lesson: Review reading exercises (Beginner & Letter level).\n• Teaching ideas & Games available.")
            .setPositiveButton("Generate New Plan", (dialog, which) -> Toast.makeText(this, "New TaRL and Classroom plans generated successfully!", Toast.LENGTH_LONG).show())
            .setNegativeButton("Close", null)
            .show());
    }

    private void showRegisterLearnerDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Register New Learner (TaRL Camp)");

        final EditText input = new EditText(this);
        input.setHint("Learner Full Name");
        input.setPadding(32, 32, 32, 32);
        builder.setView(input);

        builder.setPositiveButton("Save Learner", (dialog, which) -> {
            String name = input.getText().toString().trim();
            if (!name.isEmpty()) {
                Toast.makeText(this, "Learner '" + name + "' registered successfully!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Name cannot be empty", Toast.LENGTH_SHORT).show();
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());
        builder.show();
    }

    private void showSessionUpdateDialog() {
        new AlertDialog.Builder(this)
            .setTitle("Session 1 Updates & Progress Note")
            .setMessage("Mark attendance and update progress for learners:\n\n• John Doe: Present (Improving)\n• Jane Smith: Present (No change)\n• Alex Mwangi: Absent (-)")
            .setPositiveButton("Save Session", (dialog, which) -> Toast.makeText(this, "Session attendance and progress notes saved!", Toast.LENGTH_SHORT).show())
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void showProfileDialog() {
        new AlertDialog.Builder(this)
            .setTitle("Profile & Whole-School Counts")
            .setMessage("Profile details loaded from Coordinator account.\n\nWhole-School Counts:\n• Boys in school: 120\n• Girls in school: 135\n\nClasses: Grade 3 & 4\nSubjects: English, Maths")
            .setPositiveButton("Update Counts", (dialog, which) -> Toast.makeText(this, "School counts updated successfully!", Toast.LENGTH_SHORT).show())
            .setNegativeButton("Close", null)
            .show();
    }
}
