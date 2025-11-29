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
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            handleRingMode(((AudioManager) context.getSystemService("audio")).getRingerMode());
        }
    }

    private void handleRingMode(int i) {
        OnSystemAudioRingModeListener onSystemAudioRingModeListener;
        if (i == 0 || i == 1) {
            OnSystemAudioRingModeListener onSystemAudioRingModeListener2 = this.systemAudioRingModeListener;
            if (onSystemAudioRingModeListener2 != null) {
                onSystemAudioRingModeListener2.onSystemAudioSilentlListener();
            }
        } else if (i == 2 && (onSystemAudioRingModeListener = this.systemAudioRingModeListener) != null) {
            onSystemAudioRingModeListener.onSystemAudioNormalListener();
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
