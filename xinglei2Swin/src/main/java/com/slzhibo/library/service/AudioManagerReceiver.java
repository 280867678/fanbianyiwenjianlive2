package com.slzhibo.library.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;

public class AudioManagerReceiver extends BroadcastReceiver {
    private OnSystemAudioRingModeListener systemAudioRingModeListener;

    public interface OnSystemAudioRingModeListener {
        void onSystemAudioNormalListener();

        void onSystemAudioSilentlListener();
    }

    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction()) != null) {
            handleRingMode(((AudioManager) context.getSystemService("audio")).getRingerMode());
        }
    }

    private void handleRingMode(int i) {
        if (i == 0 || i == 1) {
            i = this.systemAudioRingModeListener;
            if (i != 0) {
                i.onSystemAudioSilentlListener();
            }
        } else if (i == 2) {
            i = this.systemAudioRingModeListener;
            if (i != 0) {
                i.onSystemAudioNormalListener();
            }
        }
    }

    public void closeListener() {
        if (this.systemAudioRingModeListener != null) {
            this.systemAudioRingModeListener = null;
        }
    }

    public void setSystemAudioRingModeListener(OnSystemAudioRingModeListener onSystemAudioRingModeListener) {
        this.systemAudioRingModeListener = onSystemAudioRingModeListener;
    }
}
