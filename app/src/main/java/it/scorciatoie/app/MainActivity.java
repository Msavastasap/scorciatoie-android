package it.scorciatoie.app;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private Button dnd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        int pad = (int) (24 * getResources().getDisplayMetrics().density);

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setPadding(pad, pad, pad, pad);

        TextView info = new TextView(this);
        info.setText(R.string.info);
        info.setTextSize(17);
        info.setGravity(Gravity.CENTER);
        box.addView(info);

        aggiungi(box, R.string.sc_nfc, Azioni.NFC);
        aggiungi(box, R.string.sc_vibrazione, Azioni.VIBRAZIONE);
        aggiungi(box, R.string.sc_suoneria, Azioni.SUONERIA);

        dnd = new Button(this);
        dnd.setOnClickListener(v -> Azioni.apriAccessoNonDisturbare(this));
        box.addView(dnd);

        setContentView(box);
    }

    @Override
    protected void onResume() {
        super.onResume();
        dnd.setText(Azioni.accessoNonDisturbare(this) ? R.string.dnd_ok : R.string.dnd_concedi);
    }

    private void aggiungi(LinearLayout box, int testo, String azione) {
        Button b = new Button(this);
        b.setText(testo);
        b.setOnClickListener(v -> Azioni.esegui(this, azione));
        box.addView(b);
    }
}
