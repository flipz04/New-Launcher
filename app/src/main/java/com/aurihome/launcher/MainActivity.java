
package com.aurihome.launcher;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private LinearLayout content;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.setBackgroundColor(Color.rgb(14, 19, 29));

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(32, 36, 32, 36);

        scroll.addView(content);
        setContentView(scroll);

        addHeading("NEW LAUNCHER");
        addDescription("Your entertainment. Your home.");

        addSection("YOUR APPS");

        addButton("Open Kodi", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openApp("org.xbmc.kodi");
            }
        });

        addButton("Open SmartTube", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSmartTube();
            }
        });

        addSection("MOVIES");

        addMovie("Featured Movie");
        addMovie("Continue Watching");
        addMovie("Recommended For You");

        addSection("COMING SOON");
        addDescription(
            "Movie artwork, trailers, and Umbrella " +
            "integration will be added after testing."
        );
    }

    private void addHeading(String text) {
        TextView title = new TextView(this);
        title.setText(text);
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setTypeface(null, 1);
        title.setPadding(0, 0, 0, 14);
        content.addView(title);
    }

    private void addSection(String text) {
        TextView heading = new TextView(this);
        heading.setText(text);
        heading.setTextColor(Color.rgb(130, 205, 255));
        heading.setTextSize(20);
        heading.setTypeface(null, 1);
        heading.setPadding(0, 32, 0, 12);
        content.addView(heading);
    }

    private void addDescription(String text) {
        TextView description = new TextView(this);
        description.setText(text);
        description.setTextColor(Color.LTGRAY);
        description.setTextSize(16);
        content.addView(description);
    }

    private void addButton(String text, View.OnClickListener action) {
        Button button = new Button(this);
        button.setText(text);
        button.setTextSize(18);
        button.setAllCaps(false);
        button.setFocusable(true);
        button.setOnClickListener(action);

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                76
            );
        params.bottomMargin = 12;
        content.addView(button, params);
    }

    private void addMovie(String name) {
        Button movie = new Button(this);
        movie.setText(name);
        movie.setTextSize(18);
        movie.setAllCaps(false);
        movie.setFocusable(true);

        movie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(
                    MainActivity.this,
                    "Movie playback is not connected yet.",
                    Toast.LENGTH_SHORT
                ).show();
            }
        });

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                90
            );
        params.bottomMargin = 12;
        content.addView(movie, params);
    }

    private void openApp(String packageName) {
        Intent intent =
            getPackageManager().getLaunchIntentForPackage(packageName);

        if (intent != null) {
            startActivity(intent);
        } else {
            Toast.makeText(
                this,
                "App not found: " + packageName,
                Toast.LENGTH_LONG
            ).show();
        }
    }

    private void openSmartTube() {
        String[] packages = {
            "com.teamsmart.videomanager.tv",
            "com.liskovsoft.smarttubetv.beta",
            "com.liskovsoft.smarttubetv"
        };

        for (String packageName : packages) {
            Intent intent =
                getPackageManager().getLaunchIntentForPackage(packageName);

            if (intent != null) {
                startActivity(intent);
                return;
            }
        }

        Toast.makeText(
            this,
            "SmartTube not found. Package may differ.",
            Toast.LENGTH_LONG
        ).show();
    }
}
