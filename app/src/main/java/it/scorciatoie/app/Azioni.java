package it.scorciatoie.app;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.provider.Settings;
import android.widget.Toast;

final class Azioni {
    static final String NFC = "it.scorciatoie.app.NFC";
    static final String VIBRAZIONE = "it.scorciatoie.app.VIBRAZIONE";
    static final String SUONERIA = "it.scorciatoie.app.SUONERIA";

    private Azioni() {}

    static void esegui(Activity a, String azione) {
        if (NFC.equals(azione)) {
            a.startActivity(new Intent(Settings.Panel.ACTION_NFC));
            return;
        }
        AudioManager am = (AudioManager) a.getSystemService(Context.AUDIO_SERVICE);
        try {
            if (VIBRAZIONE.equals(azione)) {
                minimo(am, AudioManager.STREAM_MUSIC);
                minimo(am, AudioManager.STREAM_ALARM);
                am.setRingerMode(AudioManager.RINGER_MODE_VIBRATE);
                Toast.makeText(a, R.string.ok_vibrazione, Toast.LENGTH_SHORT).show();
            } else if (SUONERIA.equals(azione)) {
                am.setRingerMode(AudioManager.RINGER_MODE_NORMAL);
                massimo(am, AudioManager.STREAM_RING);
                massimo(am, AudioManager.STREAM_NOTIFICATION);
                massimo(am, AudioManager.STREAM_MUSIC);
                massimo(am, AudioManager.STREAM_ALARM);
                massimo(am, AudioManager.STREAM_VOICE_CALL);
                Toast.makeText(a, R.string.ok_suoneria, Toast.LENGTH_SHORT).show();
            }
        } catch (SecurityException e) {
            // Succede quando "Non disturbare" è attivo e l'app non ha il relativo accesso
            Toast.makeText(a, R.string.serve_dnd, Toast.LENGTH_LONG).show();
            apriAccessoNonDisturbare(a);
        }
    }

    static boolean accessoNonDisturbare(Context c) {
        NotificationManager nm = c.getSystemService(NotificationManager.class);
        return nm != null && nm.isNotificationPolicyAccessGranted();
    }

    static void apriAccessoNonDisturbare(Activity a) {
        a.startActivity(new Intent(Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS));
    }

    private static void minimo(AudioManager am, int stream) {
        am.setStreamVolume(stream, am.getStreamMinVolume(stream), 0);
    }

    private static void massimo(AudioManager am, int stream) {
        am.setStreamVolume(stream, am.getStreamMaxVolume(stream), 0);
    }
}
