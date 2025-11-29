package com.tencent.liteav.muxer.jni;

import com.tencent.liteav.basic.log.TXCLog;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class TXSWMuxerJNI {

    /* renamed from: a */
    private long f44715a;

    /* renamed from: b */
    private volatile boolean f44716b = true;

    /* renamed from: c */
    private volatile boolean f44717c;

    /* loaded from: classes4.dex */
    public static class AVOptions {
        public int videoWidth = 960;
        public int videoHeight = 540;
        public int videoGOP = 12;
        public int audioSampleRate = 0;
        public int audioChannels = 0;
    }

    private native long init();

    private native void release(long j);

    private native void setAVParams(long j, AVOptions aVOptions);

    private native void setAudioCSD(long j, byte[] bArr);

    private native void setDstPath(long j, String str);

    private native void setVideoCSD(long j, byte[] bArr, byte[] bArr2);

    private native int start(long j);

    private native int stop(long j);

    private native int writeFrame(long j, byte[] bArr, int i, int i2, int i3, int i4, long j2);

    public TXSWMuxerJNI() {
        this.f44715a = -1L;
        this.f44715a = init();
    }

    /* renamed from: a */
    public void m28212a(AVOptions aVOptions) {
        if (this.f44716b) {
            setAVParams(this.f44715a, aVOptions);
        } else {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    /* renamed from: a */
    public void m28211a(String str) {
        if (this.f44716b) {
            setDstPath(this.f44715a, str);
        } else {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    /* renamed from: a */
    public void m28208a(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2) {
        if (this.f44716b) {
            setVideoCSD(this.f44715a, m28206b(byteBuffer, i), m28206b(byteBuffer2, i2));
        } else {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    /* renamed from: a */
    public void m28210a(ByteBuffer byteBuffer, int i) {
        if (this.f44716b) {
            setAudioCSD(this.f44715a, m28206b(byteBuffer, i));
        } else {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    /* renamed from: a */
    public int m28209a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        if (!this.f44716b) {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
            return -1;
        } else if (this.f44717c) {
            int writeFrame = writeFrame(this.f44715a, m28206b(byteBuffer, i3), i, i2, i3, i4, j);
            if (writeFrame != 0) {
                TXCLog.m29916e("TXSWMuxerJNI", "Muxer write frame error!");
            }
            return writeFrame;
        } else {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't start yet!");
            return -1;
        }
    }

    /* renamed from: a */
    public int m28213a() {
        if (this.f44716b) {
            int start = start(this.f44715a);
            if (start == 0) {
                this.f44717c = true;
            } else {
                TXCLog.m29916e("TXSWMuxerJNI", "Start Muxer Error!!!");
            }
            return start;
        }
        TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
        return -1;
    }

    /* renamed from: b */
    public int m28207b() {
        if (!this.f44716b) {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
            return -1;
        } else if (this.f44717c) {
            this.f44717c = false;
            int stop = stop(this.f44715a);
            if (stop != 0) {
                TXCLog.m29916e("TXSWMuxerJNI", "Stop Muxer Error!!!");
            }
            return stop;
        } else {
            TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't start yet!");
            return -1;
        }
    }

    /* renamed from: c */
    public void m28205c() {
        if (this.f44716b) {
            release(this.f44715a);
            this.f44716b = false;
            this.f44717c = false;
            return;
        }
        TXCLog.m29916e("TXSWMuxerJNI", "Muxer isn't init yet!");
    }

    /* renamed from: b */
    private byte[] m28206b(ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            return null;
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }
}
