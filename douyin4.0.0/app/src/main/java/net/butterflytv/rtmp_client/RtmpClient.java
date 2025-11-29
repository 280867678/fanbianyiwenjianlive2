package net.butterflytv.rtmp_client;

import java.io.IOException;

/* loaded from: classes2.dex */
public class RtmpClient {

    /* renamed from: a */
    public static final int f36359a = 1;

    /* renamed from: b */
    private long f36360b = 0;

    private native long nativeAlloc();

    private native void nativeClose(long j);

    private native boolean nativeIsConnected(long j);

    private native int nativeOpen(String str, boolean z, long j);

    private native boolean nativePause(boolean z, long j);

    private native int nativeRead(byte[] bArr, int i, int i2, long j) throws IOException;

    private native int nativeWrite(byte[] bArr, long j) throws IOException;

    static {
        System.loadLibrary("rtmp-jni");
    }

    /* loaded from: classes2.dex */
    public static class RtmpIOException extends IOException {
        public static final int OPEN_ALLOC = -1;
        public static final int OPEN_CONNECT = -3;
        public static final int OPEN_CONNECT_STREAM = -4;
        public static final int OPEN_SETUP_URL = -2;
        public final int errorCode;

        public RtmpIOException(int i) {
            this.errorCode = i;
        }
    }

    /* renamed from: a */
    public void m1923a(String str, boolean z) throws RtmpIOException {
        this.f36360b = nativeAlloc();
        int nativeOpen = nativeOpen(str, z, this.f36360b);
        if (nativeOpen != 1) {
            this.f36360b = 0L;
            throw new RtmpIOException(nativeOpen);
        }
    }

    /* renamed from: a */
    public int m1920a(byte[] bArr, int i, int i2) throws IOException {
        return nativeRead(bArr, i, i2, this.f36360b);
    }

    /* renamed from: a */
    public int m1921a(byte[] bArr) throws IOException {
        return nativeWrite(bArr, this.f36360b);
    }

    /* renamed from: a */
    public boolean m1922a(boolean z) {
        return nativePause(z, this.f36360b);
    }

    /* renamed from: a */
    public boolean m1924a() {
        return nativeIsConnected(this.f36360b);
    }

    /* renamed from: b */
    public void m1919b() {
        nativeClose(this.f36360b);
    }
}
