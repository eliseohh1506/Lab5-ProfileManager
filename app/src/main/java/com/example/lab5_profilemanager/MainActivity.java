package com.example.lab5_profilemanager;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button editBtn, mapsBtn;
    EditText editTeamName, editPostal;
    ImageView profilePic;

    // NEW: Launcher for receiving result
    private ActivityResultLauncher<Intent> avatarActivityLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editBtn = findViewById(R.id.editBtn);
        mapsBtn = findViewById(R.id.mapsBtn);
        editTeamName = findViewById(R.id.editTeamName);
        profilePic = findViewById(R.id.imageView);

        // NEW: Init launcher — receives result from ProfileActivity
        avatarActivityLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        int resId = data.getIntExtra("selectedFlagResId", -1);
                        if (resId != -1) {
                            profilePic.setImageResource(resId);
                        }
                    }
                }
        );

        // Click edit button → open ProfileActivity
        editBtn.setOnClickListener(view -> openAvatarSelector());

        // (Optional) Clicking image also opens selector
        profilePic.setOnClickListener(view -> openAvatarSelector());

        mapsBtn.setOnClickListener(this::onOpenGoogleMaps);
    }

    // NEW: Method to open ProfileActivity
    private void openAvatarSelector() {
        Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
        avatarActivityLauncher.launch(intent);
    }

    public void onOpenGoogleMaps(View view) {
        editPostal = findViewById(R.id.editPostal);

        Uri mapsIntentUri = Uri.parse("http://maps.google.co.in/maps?q=" + editPostal.getText());
        Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapsIntentUri);
        mapIntent.setPackage("com.google.android.apps.maps");
        startActivity(mapIntent);
    }
}