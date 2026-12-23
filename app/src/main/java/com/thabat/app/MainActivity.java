package com.thabat.app;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView textView = new TextView(this);
        textView.setText(R.string.app_name);
        textView.setTextSize(24);
        textView.setPadding(48, 48, 48, 48);
        setContentView(textView);
    }
}
