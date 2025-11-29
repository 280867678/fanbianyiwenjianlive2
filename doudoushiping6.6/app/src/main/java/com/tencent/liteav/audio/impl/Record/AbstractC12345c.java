package com.tencent.liteav.audio.impl.Record;

import android.content.Context;
import com.tencent.liteav.audio.AbstractC12335d;
import com.tencent.liteav.audio.TXEAudioDef;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.liteav.basic.p359a.C12398a;
import com.tomatolive.library.utils.ConstantUtils;
import java.lang.ref.WeakReference;

/* renamed from: com.tencent.liteav.audio.impl.Record.c */
/* loaded from: classes5.dex */
public abstract class AbstractC12345c {
    private static final String TAG = "AudioCenter:" + AbstractC12345c.class.getSimpleName();
    protected Context mContext;
    protected WeakReference<AbstractC12335d> mWeakRecordListener;
    protected int mSampleRate = C12398a.f42306e;
    protected int mChannels = C12398a.f42307f;
    protected int mBits = C12398a.f42309h;
    protected int mReverbType = TXEAudioDef.TXE_REVERB_TYPE_0;
    protected boolean mIsMute = false;
    protected int mAECType = TXEAudioDef.TXE_AEC_NONE;
    protected boolean mEnableHWEncoder = false;
    protected boolean mIsEarphoneOn = false;
    protected boolean mIsCustomRecord = false;
    protected float mVolume = 1.0f;
    protected int mNSMode = -1;
    protected int mVoiceKind = -1;
    protected int mVoiceEnvironment = -1;

    public abstract boolean isRecording();

    public abstract void sendCustomPCMData(byte[] bArr);

    public void setReverbParam(int i, float f) {
    }

    public abstract int stopRecord();

    public synchronized void setListener(AbstractC12335d dVar) {
        String str = TAG;
        TXCLog.m29915i(str, "setListener:" + dVar);
        if (dVar == null) {
            this.mWeakRecordListener = null;
        } else {
            this.mWeakRecordListener = new WeakReference<>(dVar);
        }
    }

    public synchronized AbstractC12335d getListener() {
        if (this.mWeakRecordListener == null) {
            return null;
        }
        return this.mWeakRecordListener.get();
    }

    public void setSamplerate(int i) {
        String str = TAG;
        TXCLog.m29915i(str, "setSampleRate: " + i);
        this.mSampleRate = i;
    }

    public void setChannels(int i) {
        String str = TAG;
        TXCLog.m29915i(str, "setChannels: " + i);
        this.mChannels = i;
    }

    public void setReverbType(int i) {
        String str = TAG;
        TXCLog.m29915i(str, "setReverbType: " + i);
        this.mReverbType = i;
    }

    public void setAECType(int i) {
        String str = TAG;
        TXCLog.m29915i(str, "setAECType: " + i);
        this.mAECType = i;
    }

    public void enableHWEncoder(boolean z) {
        String str = TAG;
        TXCLog.m29915i(str, "enableHWEncoder: " + z);
        this.mEnableHWEncoder = z;
    }

    public void setMute(boolean z) {
        String str = TAG;
        TXCLog.m29915i(str, "setMute: " + z);
        this.mIsMute = z;
    }

    public void setVolume(float f) {
        if (f <= 0.2f) {
            String str = TAG;
            TXCLog.m29913w(str, "setVolume, warning volume too low : " + f);
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        this.mVolume = f;
    }

    public void setEarphoneOn(boolean z) {
        String str = TAG;
        TXCLog.m29915i(str, "setEarphoneOn: " + z);
        this.mIsEarphoneOn = z;
    }

    public void setNoiseSuppression(int i) {
        String str = TAG;
        TXCLog.m29915i(str, "setNoiseSuppression: " + i);
        this.mNSMode = i;
    }

    public void setChangerType(int i, int i2) {
        String str = TAG;
        TXCLog.m29915i(str, "setChangerType: " + i + ConstantUtils.PLACEHOLDER_STR_ONE + i2);
        this.mVoiceKind = i;
        this.mVoiceEnvironment = i2;
    }

    public int startRecord(Context context) {
        if (context == null) {
            return 0;
        }
        this.mContext = context.getApplicationContext();
        return 0;
    }

    public void setIsCustomRecord(boolean z) {
        String str = TAG;
        TXCLog.m29915i(str, "setIsCustomRecord: " + z);
        this.mIsCustomRecord = z;
    }
}
