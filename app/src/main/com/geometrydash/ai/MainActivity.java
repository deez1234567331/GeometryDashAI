
package com.geometrydash.ai;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 40, 30, 40);
        layout.setBackgroundColor(Color.rgb(18, 18, 35));

        TextView title = new TextView(this);
        title.setText("GEOMETRY DASH AI");
        title.setTextSize(28);
        title.setTextColor(Color.CYAN);
        title.setGravity(Gravity.CENTER);

        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("AUTOMATIC PLAYER");
        subtitle.setTextColor(Color.WHITE);
        subtitle.setTextSize(18);
        subtitle.setGravity(Gravity.CENTER);

        layout.addView(subtitle);

        status = new TextView(this);
        status.setText("\nAI SYSTEM: READY\n\nAUTO PLAYER: OFF\n");
        status.setTextColor(Color.WHITE);
        status.setTextSize(18);
        status.setGravity(Gravity.CENTER);

        layout.addView(status);

        Button start = new Button(this);
        start.setText("ENABLE AUTO PLAYER");

        start.setOnClickListener(v -> {
            status.setText(
                "AUTO PLAYER SETUP\n\n" +
                "Next: Enable Android accessibility."
            );
        });

        layout.addView(start);

        Button stop = new Button(this);
        stop.setText("STOP");

        stop.setOnClickListener(v -> {
            status.setText(
                "AI SYSTEM: READY\n\nAUTO PLAYER: OFF"
            );
        });

        layout.addView(stop);

        setContentView(layout);
    }
}
