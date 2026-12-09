package it.scorciatoie.app;

import android.app.Activity;
import android.os.Bundle;

public class AzioneActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Azioni.esegui(this, getIntent().getAction());
        finish();
    }
}
