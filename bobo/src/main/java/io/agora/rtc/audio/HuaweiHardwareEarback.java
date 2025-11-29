package io.agora.rtc.audio;

import android.content.Context;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit;
import com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback;
import io.agora.rtc.internal.Logging;

/* access modifiers changed from: package-private */
public class HuaweiHardwareEarback implements IHardwareEarback {
    private static final String TAG = "HuaweiHardwareEarback";
    private int latency = 0;
    private Context mContext = null;
    private boolean mEarbackEnabled = false;
    private HwAudioKaraokeFeatureKit mHwAudioKaraokeFeatureKit = null;
    private HwAudioKit mHwAudioKit = null;
    private boolean mInited = false;
    private int volume = 0;

    public HuaweiHardwareEarback(Context context) {
        Logging.d(TAG, ">>ctor");
        this.mContext = context;
        initialize();
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void initialize() {
        if (this.mContext == null) {
            Logging.e(TAG, "mContext is null!");
            return;
        }
        Logging.d(TAG, ">>initialize");
        this.mHwAudioKit = new HwAudioKit(this.mContext, new IAudioKitCallback() {
            /* class io.agora.rtc.audio.HuaweiHardwareEarback.AnonymousClass1 */

            @Override // com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback
            public void onResult(int i) {
                if (i == 0) {
                    Logging.i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKit init success");
                } else if (i == 2) {
                    Logging.i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: audio kit not installed");
                } else if (i != 1000) {
                    Logging.e(HuaweiHardwareEarback.TAG, "IAudioKitCallback: onResult error number " + i);
                } else {
                    HuaweiHardwareEarback.this.mInited = true;
                    Logging.i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKaraokeFeatureKit init success ");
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
        Logging.d(TAG, ">>isHardwareEarbackSupported");
        boolean isKaraokeFeatureSupport = this.mHwAudioKaraokeFeatureKit.isKaraokeFeatureSupport();
        Logging.d(TAG, "isSupported " + isKaraokeFeatureSupport);
        return isKaraokeFeatureSupport;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public synchronized int setHardwareEarbackVolume(int i) {
        if (!this.mInited) {
            return -7;
        }
        Logging.d(TAG, ">>setHardwareEarbackVolume " + i);
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        int parameter = this.mHwAudioKaraokeFeatureKit.setParameter(HwAudioKaraokeFeatureKit.ParameName.CMD_SET_VOCAL_VOLUME_BASE, i);
        if (parameter != 0) {
            Logging.e(TAG, "setParameter error number " + parameter);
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
        Logging.d(TAG, ">>enableEarbackFeature " + z);
        if (!this.mHwAudioKaraokeFeatureKit.isKaraokeFeatureSupport()) {
            Logging.e(TAG, "karaoke not supported");
            return -1;
        }
        int enableKaraokeFeature = this.mHwAudioKaraokeFeatureKit.enableKaraokeFeature(z);
        if (enableKaraokeFeature != 0) {
            Logging.e(TAG, "enableKaraokeFeature failed ret " + enableKaraokeFeature);
            return -1;
        }
        this.mEarbackEnabled = z;
        if (this.mEarbackEnabled) {
            this.latency = this.mHwAudioKaraokeFeatureKit.getKaraokeLatency();
            Logging.i(TAG, "latency " + this.latency);
        }
        return 0;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void destroy() {
        Logging.d(TAG, ">>destroy");
        this.mHwAudioKaraokeFeatureKit.destroy();
        this.mHwAudioKit.destroy();
    }

    /* access modifiers changed from: protected */
    public void finalize() throws Throwable {
        Logging.d(TAG, ">>finalize");
        destroy();
        super.finalize();
    }
}
