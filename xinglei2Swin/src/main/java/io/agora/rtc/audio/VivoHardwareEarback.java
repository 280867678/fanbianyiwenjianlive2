package io.agora.rtc.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import io.agora.rtc.internal.Logging;
import java.util.StringTokenizer;

class VivoHardwareEarback implements IHardwareEarback {
    private static final String KEY_KTV_MODE = "vivo_ktv_mode";
    private static final String KEY_MIC_TYPE = "vivo_ktv_mic_type";
    private static final String KEY_PLAY_SRC = "vivo_ktv_play_source";
    private static final String KEY_VOL_MIC = "vivo_ktv_volume_mic";
    private static final String TAG = "VivoHardwareEarback Java";
    private AudioManager mAudioManager = null;
    private Context mContext = null;

    public VivoHardwareEarback(Context context) {
        this.mContext = context;
        initialize();
    }

    public void initialize() {
        Context context = this.mContext;
        if (context == null) {
            Logging.e(TAG, "mContext should not be null!");
        } else {
            this.mAudioManager = (AudioManager) context.getSystemService("audio");
        }
    }

    public boolean isHardwareEarbackSupported() {
        if (this.mAudioManager != null && Build.MANUFACTURER.trim().contains("vivo")) {
            AudioManager audioManager = this.mAudioManager;
            String str = KEY_MIC_TYPE;
            StringTokenizer stringTokenizer = new StringTokenizer(audioManager.getParameters(str), "=");
            if (2 == stringTokenizer.countTokens() && stringTokenizer.nextToken().equals(str)) {
                int parseInt = Integer.parseInt(stringTokenizer.nextToken());
                if (1 == parseInt || parseInt == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public synchronized int setHardwareEarbackVolume(int i) {
        if (i < 0) {
            i = 0;
        }
        if (15 < i) {
            i = 15;
        }
        if (this.mAudioManager == null) {
            return -1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(KEY_VOL_MIC);
        stringBuilder.append("=");
        stringBuilder.append(i);
        this.mAudioManager.setParameters(stringBuilder.toString());
        return 0;
    }

    public synchronized int enableEarbackFeature(boolean z) {
        return true;
    }

    public void destroy() {
        this.mAudioManager = null;
        this.mContext = null;
    }

    protected void finalize() throws Throwable {
        destroy();
        super.finalize();
    }
}
