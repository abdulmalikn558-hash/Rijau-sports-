package com.rijausports.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.WHITE);
        layout.setPadding(30, 50, 30, 30);

        TextView title = new TextView(this);
        title.setText("RIJAU SPORTS ⚽");
        title.setTextSize(30);
        title.setTextColor(Color.BLUE);

        TextView welcome = new TextView(this);
        welcome.setText("Welcome to Rijau Sports\nFootball News • Live Scores\nNigeria & World Football\n\nBy Abdulmalik Nasir");
        welcome.setTextSize(18);
        welcome.setTextColor(Color.BLACK);

        layout.addView(title);
        layout.addView(welcome);

        setContentView(layout);
    }
}
