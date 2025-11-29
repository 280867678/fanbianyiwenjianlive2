package com.tencent.liteav.muxer.jni;

import com.tencent.liteav.basic.log.TXCLog;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class TXSWMuxerJNI {

    /* renamed from: a  reason: collision with root package name */
    private long f1294a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f1295b = true;
    private volatile boolean c;

    /* loaded from: classes3.dex */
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
        this.f1294a = -1L;
        this.f1294a = init();
    }

    public void a(AVOptions aVOptions) {
        if (this.f1295b) {
            setAVParams(this.f1294a, aVOptions);
        } else {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    public void a(String str) {
        if (this.f1295b) {
            setDstPath(this.f1294a, str);
        } else {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    public void a(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2) {
        if (this.f1295b) {
            setVideoCSD(this.f1294a, b(byteBuffer, i), b(byteBuffer2, i2));
        } else {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    public void a(ByteBuffer byteBuffer, int i) {
        if (this.f1295b) {
            setAudioCSD(this.f1294a, b(byteBuffer, i));
        } else {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
        }
    }

    public int a(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        if (!this.f1295b) {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
            return -1;
        } else if (this.c) {
            int writeFrame = writeFrame(this.f1294a, b(byteBuffer, i3), i, i2, i3, i4, j);
            if (writeFrame != 0) {
                TXCLog.e("TXSWMuxerJNI", "Muxer write frame error!");
            }
            return writeFrame;
        } else {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't start yet!");
            return -1;
        }
    }

    public int a() {
        if (this.f1295b) {
            int start = start(this.f1294a);
            if (start == 0) {
                this.c = true;
            } else {
                TXCLog.e("TXSWMuxerJNI", "Start Muxer Error!!!");
            }
            return start;
        }
        TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
        return -1;
    }

    public int b() {
        if (!this.f1295b) {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
            return -1;
        } else if (this.c) {
            this.c = false;
            int stop = stop(this.f1294a);
            if (stop != 0) {
                TXCLog.e("TXSWMuxerJNI", "Stop Muxer Error!!!");
            }
            return stop;
        } else {
            TXCLog.e("TXSWMuxerJNI", "Muxer isn't start yet!");
            return -1;
        }
    }

    public void c() {
        if (this.f1295b) {
            release(this.f1294a);
            this.f1295b = false;
            this.c = false;
            return;
        }
        TXCLog.e("TXSWMuxerJNI", "Muxer isn't init yet!");
    }

    private byte[] b(ByteBuffer byteBuffer, int i) {
        if (byteBuffer == null) {
            return null;
        }
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return bArr;
    }
}
