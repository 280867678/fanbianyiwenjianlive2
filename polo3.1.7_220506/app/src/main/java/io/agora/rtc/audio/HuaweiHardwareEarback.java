package io.agora.rtc.audio;

import android.content.Context;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKaraokeFeatureKit;
import com.huawei.multimedia.audiokit.interfaces.HwAudioKit;
import io.agora.rtc.internal.Logging;
import p067e.p254m.p255a.p257b.p258a.IAudioKitCallback;

/* loaded from: classes2.dex */
public class HuaweiHardwareEarback implements IHardwareEarback {
    public static final String TAG = "HuaweiHardwareEarback";
    public Context mContext;
    public HwAudioKit mHwAudioKit = null;
    public HwAudioKaraokeFeatureKit mHwAudioKaraokeFeatureKit = null;
    public boolean mInited = false;
    public boolean mEarbackEnabled = false;
    public int latency = 0;
    public int volume = 0;

    public HuaweiHardwareEarback(Context context) {
        this.mContext = null;
        Logging.m133d(TAG, ">>ctor");
        this.mContext = context;
        initialize();
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void destroy() {
        Logging.m133d(TAG, ">>destroy");
        this.mHwAudioKaraokeFeatureKit.m18792a();
        this.mHwAudioKit.m18773a();
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public synchronized int enableEarbackFeature(boolean z) {
        if (!this.mInited) {
            return -7;
        }
        Logging.m133d(TAG, ">>enableEarbackFeature " + z);
        if (!this.mHwAudioKaraokeFeatureKit.m18777c()) {
            Logging.m131e(TAG, "karaoke not supported");
            return -1;
        }
        int a = this.mHwAudioKaraokeFeatureKit.m18782a(z);
        if (a != 0) {
            Logging.m131e(TAG, "enableKaraokeFeature failed ret " + a);
            return -1;
        }
        this.mEarbackEnabled = z;
        if (this.mEarbackEnabled) {
            this.latency = this.mHwAudioKaraokeFeatureKit.m18781b();
            Logging.m128i(TAG, "latency " + this.latency);
        }
        return 0;
    }

    public void finalize() throws Throwable {
        Logging.m133d(TAG, ">>finalize");
        destroy();
        super.finalize();
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public void initialize() {
        if (this.mContext == null) {
            Logging.m131e(TAG, "mContext is null!");
            return;
        }
        Logging.m133d(TAG, ">>initialize");
        this.mHwAudioKit = new HwAudioKit(this.mContext, new IAudioKitCallback() { // from class: io.agora.rtc.audio.HuaweiHardwareEarback.1
            @Override // p067e.p254m.p255a.p257b.p258a.IAudioKitCallback
            public void onResult(int i) {
                if (i == 0) {
                    Logging.m128i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKit init success");
                } else if (i == 2) {
                    Logging.m128i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: audio kit not installed");
                } else if (i != 1000) {
                    Logging.m131e(HuaweiHardwareEarback.TAG, "IAudioKitCallback: onResult error number " + i);
                } else {
                    HuaweiHardwareEarback.this.mInited = true;
                    Logging.m128i(HuaweiHardwareEarback.TAG, "IAudioKitCallback: HwAudioKaraokeFeatureKit init success ");
                }
            }
        });
        this.mHwAudioKit.m18763b();
        this.mHwAudioKaraokeFeatureKit = (HwAudioKaraokeFeatureKit) this.mHwAudioKit.m18770a(HwAudioKit.FeatureType.HWAUDIO_FEATURE_KARAOKE);
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public boolean isHardwareEarbackSupported() {
        if (!this.mInited) {
            return false;
        }
        Logging.m133d(TAG, ">>isHardwareEarbackSupported");
        boolean c = this.mHwAudioKaraokeFeatureKit.m18777c();
        Logging.m133d(TAG, "isSupported " + c);
        return c;
    }

    @Override // io.agora.rtc.audio.IHardwareEarback
    public synchronized int setHardwareEarbackVolume(int i) {
        if (!this.mInited) {
            return -7;
        }
        Logging.m133d(TAG, ">>setHardwareEarbackVolume " + i);
        if (i < 0) {
            i = 0;
        } else if (i > 100) {
            i = 100;
        }
        int a = this.mHwAudioKaraokeFeatureKit.m18789a(HwAudioKaraokeFeatureKit.ParameName.CMD_SET_VOCAL_VOLUME_BASE, i);
        if (a != 0) {
            Logging.m131e(TAG, "setParameter error number " + a);
            return -1;
        }
        this.volume = i;
        return 0;
    }
}
