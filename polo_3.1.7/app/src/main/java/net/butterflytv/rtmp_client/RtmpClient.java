package net.butterflytv.rtmp_client;

import java.io.IOException;

/* loaded from: classes2.dex */
public class RtmpClient {

    /* renamed from: a  reason: collision with root package name */
    public long f14964a = 0;

    /* loaded from: classes2.dex */
    public static class RtmpIOException extends IOException {
        public static final int OPEN_ALLOC = -1;
        public static final int OPEN_CONNECT = -3;
        public static final int OPEN_CONNECT_STREAM = -4;
        public static final int OPEN_SETUP_URL = -2;
        public final int errorCode;

        public RtmpIOException(int i2) {
            this.errorCode = i2;
        }
    }

    static {
        System.loadLibrary("rtmp-jni");
    }

    public void a(String str, boolean z) throws RtmpIOException {
        this.f14964a = nativeAlloc();
        int nativeOpen = nativeOpen(str, z, this.f14964a);
        if (nativeOpen != 1) {
            this.f14964a = 0L;
            throw new RtmpIOException(nativeOpen);
        }
    }

    public final native long nativeAlloc();

    public final native void nativeClose(long j);

    public final native int nativeOpen(String str, boolean z, long j);

    public final native int nativeRead(byte[] bArr, int i2, int i3, long j) throws IOException;

    public int a(byte[] bArr, int i2, int i3) throws IOException {
        return nativeRead(bArr, i2, i3, this.f14964a);
    }

    public void a() {
        nativeClose(this.f14964a);
    }
}
