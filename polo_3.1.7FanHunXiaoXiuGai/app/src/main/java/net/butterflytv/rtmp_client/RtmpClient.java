package net.butterflytv.rtmp_client;

import java.io.IOException;

/* loaded from: classes2.dex */
public class RtmpClient {

    /* renamed from: a */
    public long f21324a = 0;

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

    static {
        System.loadLibrary("rtmp-jni");
    }

    /* renamed from: a */
    public void m45a(String str, boolean z) throws RtmpIOException {
        this.f21324a = nativeAlloc();
        int nativeOpen = nativeOpen(str, z, this.f21324a);
        if (nativeOpen != 1) {
            this.f21324a = 0L;
            throw new RtmpIOException(nativeOpen);
        }
    }

    public final native long nativeAlloc();

    public final native void nativeClose(long j);

    public final native int nativeOpen(String str, boolean z, long j);

    public final native int nativeRead(byte[] bArr, int i, int i2, long j) throws IOException;

    /* renamed from: a */
    public int m44a(byte[] bArr, int i, int i2) throws IOException {
        return nativeRead(bArr, i, i2, this.f21324a);
    }

    /* renamed from: a */
    public void m46a() {
        nativeClose(this.f21324a);
    }
}
