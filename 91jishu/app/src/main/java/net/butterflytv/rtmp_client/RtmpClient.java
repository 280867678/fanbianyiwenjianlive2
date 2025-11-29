package net.butterflytv.rtmp_client;

import java.io.IOException;

/* loaded from: classes2.dex */
public class RtmpClient {

    /* renamed from: a */
    private long f30714a = 0;

    /* renamed from: b */
    private int f30715b = 10000;

    /* renamed from: c */
    private int f30716c = 10000;

    /* renamed from: net.butterflytv.rtmp_client.RtmpClient$a */
    /* loaded from: classes2.dex */
    public static class C7782a extends IOException {

        /* renamed from: a */
        public final int f30717a;

        public C7782a(int i) {
            super("RTMP error: " + i);
            this.f30717a = i;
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
        nativeClose(this.f30714a);
        this.f30714a = 0L;
    }

    /* renamed from: b */
    public void m190b(String str, boolean z) {
        long nativeAlloc = nativeAlloc();
        this.f30714a = nativeAlloc;
        if (nativeAlloc != 0) {
            int nativeOpen = nativeOpen(str, z, nativeAlloc, this.f30715b, this.f30716c);
            if (nativeOpen == 0) {
                return;
            }
            this.f30714a = 0L;
            throw new C7782a(nativeOpen);
        }
        throw new C7782a(-2);
    }

    /* renamed from: c */
    public int m189c(byte[] bArr, int i, int i2) {
        int nativeRead = nativeRead(bArr, i, i2, this.f30714a);
        if (nativeRead >= 0 || nativeRead == -1) {
            return nativeRead;
        }
        throw new C7782a(nativeRead);
    }
}
