package io.agora.rtc.audio;

import android.content.Context;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit;
import com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback;
import io.agora.rtc.internal.Logging;

/* loaded from: classes11.dex */
class HuaweiHardwareEarback implements IHardwareEarback {
    private static final String TAG = "HuaweiHardwareEarback";
    private Context mContext;
    private HwAudioKit mHwAudioKit = null;
    private HwAudioKaraokeFeatureKit mHwAudioKaraokeFeatureKit = null;
    private boolean mInited = false;
    private boolean mEarbackEnabled = false;
    private int latency = 0;
    private int volume = 0;

    public HuaweiHardwareEarback(Context context) {
        this.mContext = null;
        Logging.m127d(TAG, ">>ctor");
        this.mContext = context;
        initialize();
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void initialize() {
        if (this.mContext == null) {
            Logging.m125e(TAG, "mContext is null!");
            return;
        }
        Logging.m127d(TAG, ">>initialize");
        this.mHwAudioKit = new HwAudioKit(this.mContext, new IAudioKitCallback() { // from class: io.agora.rtc.audio.HuaweiHardwareEarback.1
            @Override // com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback
            public void onResult(int i) {
                if (i == 0) {
                    Logging.m122i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKit init success");
                } else if (i == 2) {
                    Logging.m122i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: audio kit not installed");
                } else if (i != 1000) {
                    Logging.m125e(HuaweiHardwareEarback.TAG, "IAudioKitCallback: onResult error number " + i);
                } else {
                    HuaweiHardwareEarback.this.mInited = true;
                    Logging.m122i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKaraokeFeatureKit init success ");
                }
            }
        });
        this.mHwAudioKit.initialize();
        this.mHwAudioKaraokeFeatureKit = (HwAudioKaraokeFeatureKit) this.mHwAudioKit.createFeature(HwAudioKit.FeatureType.HWAUDIO_FEATURE_KARAOKE);
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public boolean isHardwareEarbackSupported() {
        if (!this.mInited) {
            return false;
        }
        Logging.m127d(TAG, ">>isHardwareEarbackSupported");
        boolean isKaraokeFeatureSupport = this.mHwAudioKaraokeFeatureKit.isKaraokeFeatureSupport();
        Logging.m127d(TAG, "isSupported " + isKaraokeFeatureSupport);
        return isKaraokeFeatureSupport;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public synchronized int setHardwareEarbackVolume(int i) {
        if (!this.mInited) {
            return -7;
        }
        Logging.m127d(TAG, ">>setHardwareEarbackVolume " + i);
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        int parameter = this.mHwAudioKaraokeFeatureKit.setParameter(HwAudioKaraokeFeatureKit.ParameName.CMD_SET_VOCAL_VOLUME_BASE, i);
        if (parameter != 0) {
            Logging.m125e(TAG, "setParameter error number " + parameter);
            return -1;
        }
        this.volume = i;
        return 0;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public synchronized int enableEarbackFeature(boolean z) {
        if (!this.mInited) {
            return -7;
        }
        Logging.m127d(TAG, ">>enableEarbackFeature " + z);
        if (!this.mHwAudioKaraokeFeatureKit.isKaraokeFeatureSupport()) {
            Logging.m125e(TAG, "karaoke not supported");
            return -1;
        }
        int enableKaraokeFeature = this.mHwAudioKaraokeFeatureKit.enableKaraokeFeature(z);
        if (enableKaraokeFeature != 0) {
            Logging.m125e(TAG, "enableKaraokeFeature failed ret " + enableKaraokeFeature);
            return -1;
        }
        this.mEarbackEnabled = z;
        if (this.mEarbackEnabled) {
            this.latency = this.mHwAudioKaraokeFeatureKit.getKaraokeLatency();
            Logging.m122i(TAG, "latency " + this.latency);
        }
        return 0;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void destroy() {
        Logging.m127d(TAG, ">>destroy");
        this.mHwAudioKaraokeFeatureKit.destroy();
        this.mHwAudioKit.destroy();
    }

    protected void finalize() throws Throwable {
        Logging.m127d(TAG, ">>finalize");
        destroy();
        super.finalize();
    }
}
