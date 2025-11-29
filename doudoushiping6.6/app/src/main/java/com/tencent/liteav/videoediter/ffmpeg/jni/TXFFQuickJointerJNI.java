package com.tencent.liteav.videoediter.ffmpeg.jni;

import android.util.Log;
import com.tencent.liteav.basic.log.TXCLog;
import java.util.List;

/* loaded from: classes5.dex */
public class TXFFQuickJointerJNI {
    private static final String TAG = "TXFFQuickJointerJNI";
    private long handle;
    private boolean isInitSuccess;
    private AbstractC13014a mCallback;
    private int mTotalVideoNums;

    /* renamed from: com.tencent.liteav.videoediter.ffmpeg.jni.TXFFQuickJointerJNI$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13014a {
        /* renamed from: a */
        void mo27461a(float f);
    }

    private native void destroy(long j);

    private native int getVideoHeight(long j);

    private native int getVideoWidth(long j);

    private native long init();

    private native void setDstPath(long j, String str);

    private native void setSrcPaths(long j, String[] strArr);

    private native int start(long j);

    private native int stop(long j);

    private native int verify(long j);

    public TXFFQuickJointerJNI() {
        this.handle = -1L;
        this.handle = init();
        if (this.handle != -1) {
            this.isInitSuccess = true;
        }
    }

    public synchronized void destroy() {
        if (this.isInitSuccess) {
            destroy(this.handle);
            this.isInitSuccess = false;
            this.handle = -1L;
        }
    }

    public synchronized int getVideoWidth() {
        if (!this.isInitSuccess) {
            return 0;
        }
        return getVideoWidth(this.handle);
    }

    public synchronized int getVideoHeight() {
        if (!this.isInitSuccess) {
            return 0;
        }
        return getVideoHeight(this.handle);
    }

    public synchronized void setSrcPaths(List<String> list) {
        if (this.isInitSuccess) {
            if (!(list == null || list.size() == 0)) {
                this.mTotalVideoNums = list.size();
                String[] strArr = new String[list.size()];
                for (int i = 0; i < list.size(); i++) {
                    strArr[i] = list.get(i);
                }
                setSrcPaths(this.handle, strArr);
            }
            TXCLog.m29916e(TAG, "quick joiner path empty!!!");
        }
    }

    public synchronized void setDstPath(String str) {
        if (this.isInitSuccess) {
            setDstPath(this.handle, str);
        }
    }

    public synchronized int start() {
        if (!this.isInitSuccess) {
            return -1;
        }
        if (this.mTotalVideoNums == 0) {
            TXCLog.m29916e(TAG, "quick joiner path empty!!!");
            return -1;
        }
        return start(this.handle);
    }

    public synchronized int verify() {
        if (!this.isInitSuccess) {
            return -1;
        }
        return verify(this.handle);
    }

    public synchronized void stop() {
        if (this.isInitSuccess) {
            stop(this.handle);
        }
    }

    public void setOnJoinerCallback(AbstractC13014a aVar) {
        this.mCallback = aVar;
    }

    public void callbackFromNative(int i) {
        Log.i(TAG, "callbackFromNative: index = " + i);
        AbstractC13014a aVar = this.mCallback;
        if (aVar != null) {
            int i2 = this.mTotalVideoNums;
            aVar.mo27461a(i2 > 0 ? (i + 1) / i2 : 0.0f);
        }
    }
}
