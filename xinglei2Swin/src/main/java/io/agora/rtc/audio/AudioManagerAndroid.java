package io.agora.rtc.audio;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build.VERSION;
import com.yanzhenjie.permission.Permission;

class AudioManagerAndroid {
    private static final int DEFAULT_FRAMES_PER_BUFFER = 256;
    private static final int DEFAULT_SAMPLING_RATE = 44100;
    private AudioManager audioManager;
    private int mAudioLowLatencyOutputFrameSize = 256;
    private boolean mAudioLowLatencySupported;
    private int mNativeOutputSampleRate = DEFAULT_SAMPLING_RATE;
    private Context mcontext;

    private AudioManagerAndroid(Context context) {
        this.mcontext = context;
        this.audioManager = (AudioManager) context.getSystemService("audio");
        if (VERSION.SDK_INT >= 17) {
            String property = this.audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE");
            if (property != null) {
                this.mNativeOutputSampleRate = Integer.parseInt(property);
            }
            property = this.audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER");
            if (property != null) {
                this.mAudioLowLatencyOutputFrameSize = Integer.parseInt(property);
            }
        }
        this.mAudioLowLatencySupported = context.getPackageManager().hasSystemFeature("android.hardware.audio.low_latency");
    }

    private int getNativeOutputSampleRate() {
        return this.mNativeOutputSampleRate;
    }

    private boolean isAudioLowLatencySupported() {
        return this.mAudioLowLatencySupported;
    }

    private int getAudioLowLatencyOutputFrameSize() {
        return this.mAudioLowLatencyOutputFrameSize;
    }

    private int QuerySpeakerStatus() {
        if (this.audioManager.isBluetoothScoOn()) {
            return 5;
        }
        if (this.audioManager.isWiredHeadsetOn()) {
            return 0;
        }
        return this.audioManager.isSpeakerphoneOn() ? 3 : 1;
    }

    private int SetPlayoutSpeaker(boolean z) {
        this.audioManager.setSpeakerphoneOn(z);
        return false;
    }

    private int SetAudioMode(int i) {
        if (i == 0) {
            this.audioManager.setMode(0);
        } else if (i == 1) {
            this.audioManager.setMode(1);
        } else if (i == 2) {
            this.audioManager.setMode(2);
        } else if (i != 3) {
            this.audioManager.setMode(0);
        } else {
            this.audioManager.setMode(3);
        }
        return 0;
    }

    private int GetAudioMode(int i) {
        return this.audioManager.getMode();
    }

    private boolean isHardwareEarbackSupported() {
        Context context = this.mcontext;
        return context != null ? HardwareEarbackController.getInstance(context).isHardwareEarbackSupported() : false;
    }

    private int enableHardwareEarback(boolean z) {
        Context context = this.mcontext;
        return context != null ? HardwareEarbackController.getInstance(context).enableHardwareEarback(z) : true;
    }

    private int setHardwareEarbackVolume(int i) {
        Context context = this.mcontext;
        return context != null ? HardwareEarbackController.getInstance(context).setHardwareEarbackVolume(i) : -1;
    }

    private boolean checkAudioPermission() {
        Context context = this.mcontext;
        if (context != null && context.checkCallingOrSelfPermission(Permission.RECORD_AUDIO) == 0) {
            if (this.mcontext.checkCallingOrSelfPermission("android.permission.MODIFY_AUDIO_SETTINGS") == 0) {
                return true;
            }
        }
        return false;
    }
}
