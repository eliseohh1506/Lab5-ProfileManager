package com.example.lab5_profilemanager;

import static com.example.lab5_profilemanager.R.id.*;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
    }

    @SuppressLint("NonConstantResourceId")
    public void SetTeamIcon(View view) {
        int selectedDrawableId;

        int viewId = view.getId();
        if (viewId == R.id.flag_ca_view) {
            selectedDrawableId = R.drawable.flag_ca;
        } else if (viewId == R.id.flag_fr_view) {
            selectedDrawableId = R.drawable.flag_fr;
        } else if (viewId == R.id.flag_us_view) {
            selectedDrawableId = R.drawable.flag_us;
        } else if (viewId == R.id.flag_uk_view) {
            selectedDrawableId = R.drawable.flag_uk;
        } else if (viewId == R.id.flag_eg_view) {
            selectedDrawableId = R.drawable.flag_eg;
        } else if (viewId == R.id.flag_jp_view) {
            selectedDrawableId = R.drawable.flag_jp;
        } else if (viewId == R.id.flag_kr_view) {
            selectedDrawableId = R.drawable.flag_kr;
        } else if (viewId == R.id.flag_tr_view) {
            selectedDrawableId = R.drawable.flag_tr;
        } else if (viewId == R.id.flag_sp_view) {
            selectedDrawableId = R.drawable.flag_sp;
        } else {
            selectedDrawableId = R.drawable.flag_fr;
        }

        Intent resultIntent = new Intent();
        resultIntent.putExtra("selectedFlagResId", selectedDrawableId);
        setResult(RESULT_OK, resultIntent);
        finish();
    }
}
