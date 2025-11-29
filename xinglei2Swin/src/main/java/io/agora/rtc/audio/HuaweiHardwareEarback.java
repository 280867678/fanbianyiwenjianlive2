package io.agora.rtc.audio;

import android.content.Context;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit$ParameName;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit.FeatureType;
import com.huawei.multimedia.audiokit.interfaces.IAudioKitCallback;
import io.agora.rtc.internal.Logging;

class HuaweiHardwareEarback implements IHardwareEarback {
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

    public void initialize() {
        Context context = this.mContext;
        String str = TAG;
        if (context == null) {
            Logging.e(str, "mContext is null!");
            return;
        }
        Logging.d(str, ">>initialize");
        this.mHwAudioKit = new HwAudioKit(this.mContext, new IAudioKitCallback() {
            public void onResult(int i) {
                String str = HuaweiHardwareEarback.TAG;
                if (i == 0) {
                    Logging.i(str, "IAudioKitCallback: HwAudioKit init success");
                } else if (i == 2) {
                    Logging.i(str, "IAudioKitCallback: audio kit not installed");
                } else if (i != 1000) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("IAudioKitCallback: onResult error number ");
                    stringBuilder.append(i);
                    Logging.e(str, stringBuilder.toString());
                } else {
                    HuaweiHardwareEarback.this.mInited = true;
                    Logging.i(str, "IAudioKitCallback: HwAudioKaraokeFeatureKit init success ");
                }
            }
        });
        this.mHwAudioKit.initialize();
        this.mHwAudioKaraokeFeatureKit = (HwAudioKaraokeFeatureKit) this.mHwAudioKit.createFeature(FeatureType.HWAUDIO_FEATURE_KARAOKE);
    }

    public boolean isHardwareEarbackSupported() {
        if (!this.mInited) {
            return false;
        }
        String str = TAG;
        Logging.d(str, ">>isHardwareEarbackSupported");
        boolean isKaraokeFeatureSupport = this.mHwAudioKaraokeFeatureKit.isKaraokeFeatureSupport();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isSupported ");
        stringBuilder.append(isKaraokeFeatureSupport);
        Logging.d(str, stringBuilder.toString());
        return isKaraokeFeatureSupport;
    }

    public synchronized int setHardwareEarbackVolume(int i) {
        if (!this.mInited) {
            return -7;
        }
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(">>setHardwareEarbackVolume ");
        stringBuilder.append(i);
        Logging.d(str, stringBuilder.toString());
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        int parameter = this.mHwAudioKaraokeFeatureKit.setParameter(HwAudioKaraokeFeatureKit$ParameName.CMD_SET_VOCAL_VOLUME_BASE, i);
        if (parameter != 0) {
            i = TAG;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("setParameter error number ");
            stringBuilder2.append(parameter);
            Logging.e(i, stringBuilder2.toString());
            return -1;
        }
        this.volume = i;
        return 0;
    }

    public synchronized int enableEarbackFeature(boolean z) {
        if (!this.mInited) {
            return true;
        }
        String str = TAG;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(">>enableEarbackFeature ");
        stringBuilder.append(z);
        Logging.d(str, stringBuilder.toString());
        if (this.mHwAudioKaraokeFeatureKit.isKaraokeFeatureSupport()) {
            int enableKaraokeFeature = this.mHwAudioKaraokeFeatureKit.enableKaraokeFeature(z);
            if (enableKaraokeFeature != 0) {
                z = TAG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("enableKaraokeFeature failed ret ");
                stringBuilder2.append(enableKaraokeFeature);
                Logging.e(z, stringBuilder2.toString());
                return -1;
            }
            this.mEarbackEnabled = z;
            if (this.mEarbackEnabled) {
                this.latency = this.mHwAudioKaraokeFeatureKit.getKaraokeLatency();
                z = TAG;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("latency ");
                stringBuilder3.append(this.latency);
                Logging.i(z, stringBuilder3.toString());
            }
            return false;
        }
        Logging.e(TAG, "karaoke not supported");
        return -1;
    }

    public void destroy() {
        Logging.d(TAG, ">>destroy");
        this.mHwAudioKaraokeFeatureKit.destroy();
        this.mHwAudioKit.destroy();
    }

    protected void finalize() throws Throwable {
        Logging.d(TAG, ">>finalize");
        destroy();
        super.finalize();
    }
}
