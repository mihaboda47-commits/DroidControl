
package com.droidcontrol;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(18, 20, 28));

        TextView title = new TextView(this);
        title.setText("DroidControl");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);

        TextView status = new TextView(this);
        status.setText("\nСтатус: не подключено");
        status.setTextSize(17);
        status.setTextColor(Color.LTGRAY);
        status.setGravity(Gravity.CENTER);

        Button connect = new Button(this);
        connect.setText("Начать демонстрацию экрана");

        connect.setOnClickListener(v -> {
            android.media.projection.MediaProjectionManager manager =
                (android.media.projection.MediaProjectionManager)
                getSystemService(MEDIA_PROJECTION_SERVICE);

            startActivityForResult(
                manager.createScreenCaptureIntent(), 100
            );
        });

        layout.addView(title);
        layout.addView(status);
        layout.addView(connect);

        setContentView(layout);
    }
}
