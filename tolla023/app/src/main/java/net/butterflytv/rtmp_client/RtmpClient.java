package net.butterflytv.rtmp_client;

import java.io.IOException;

/* loaded from: classes2.dex */
public class RtmpClient {

    /* renamed from: a */
    private long f31612a = 0;

    /* renamed from: b */
    private int f31613b = 10000;

    /* renamed from: c */
    private int f31614c = 10000;

    /* renamed from: net.butterflytv.rtmp_client.RtmpClient$a */
    /* loaded from: classes2.dex */
    public static class C8158a extends IOException {

        /* renamed from: a */
        public final int f31615a;

        public C8158a(int i) {
            super("RTMP error: " + i);
            this.f31615a = i;
        }
    }

    static {
        System.loadLibrary("rtmp-jni");
    }

    private native long nativeAlloc();

    private native void nativeClose(long j);

    private native int nativeOpen(String str, boolean z, long j, int i, int i2);

    private native int nativeRead(byte[] bArr, int i, int i2, long j);

    /* renamed from: a */
    public void m191a() {
        nativeClose(this.f31612a);
        this.f31612a = 0L;
    }

    /* renamed from: b */
    public void m190b(String str, boolean z) {
        long nativeAlloc = nativeAlloc();
        this.f31612a = nativeAlloc;
        if (nativeAlloc != 0) {
            int nativeOpen = nativeOpen(str, z, nativeAlloc, this.f31613b, this.f31614c);
            if (nativeOpen == 0) {
                return;
            }
            this.f31612a = 0L;
            throw new C8158a(nativeOpen);
        }
        throw new C8158a(-2);
    }

    /* renamed from: c */
    public int m189c(byte[] bArr, int i, int i2) {
        int nativeRead = nativeRead(bArr, i, i2, this.f31612a);
        if (nativeRead >= 0 || nativeRead == -1) {
            return nativeRead;
        }
        throw new C8158a(nativeRead);
    }
}
