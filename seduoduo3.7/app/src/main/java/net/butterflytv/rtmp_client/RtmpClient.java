package net.butterflytv.rtmp_client;

import de.robv.android.xposed.callbacks.XCallback;
import java.io.IOException;

/* loaded from: classes.dex */
public class RtmpClient {

    /* renamed from: a */
    public long f41111a = 0;

    /* renamed from: b */
    public int f41112b = XCallback.PRIORITY_HIGHEST;

    /* renamed from: c */
    public int f41113c = XCallback.PRIORITY_HIGHEST;

    /* loaded from: classes.dex */
    public static class RtmpIOException extends IOException {

        /* renamed from: a */
        public final int f41114a;

        public RtmpIOException(int i) {
            super("RTMP error: " + i);
            this.f41114a = i;
        }
    }

    static {
        System.loadLibrary("rtmp-jni");
    }

    private native long nativeAlloc();

    private native void nativeClose(long j);

    private native boolean nativeIsConnected(long j);

    private native int nativeOpen(String str, boolean z, long j, int i, int i2);

    private native int nativePause(boolean z, long j) throws IllegalStateException;

    private native int nativeRead(byte[] bArr, int i, int i2, long j) throws IllegalStateException;

    private native int nativeWrite(byte[] bArr, int i, int i2, long j) throws IllegalStateException;

    /* renamed from: a */
    public void m3523a(String str, boolean z) throws RtmpIOException {
        this.f41111a = nativeAlloc();
        long j = this.f41111a;
        if (j != 0) {
            int nativeOpen = nativeOpen(str, z, j, this.f41112b, this.f41113c);
            if (nativeOpen != 0) {
                this.f41111a = 0L;
                throw new RtmpIOException(nativeOpen);
            }
            return;
        }
        throw new RtmpIOException(-2);
    }

    /* renamed from: a */
    public int m3522a(byte[] bArr, int i, int i2) throws RtmpIOException, IllegalStateException {
        int nativeRead = nativeRead(bArr, i, i2, this.f41111a);
        if (nativeRead >= 0 || nativeRead == -1) {
            return nativeRead;
        }
        throw new RtmpIOException(nativeRead);
    }

    /* renamed from: a */
    public void m3524a() {
        nativeClose(this.f41111a);
        this.f41111a = 0L;
    }
}
