package net.butterflytv.rtmp_client;

import java.io.IOException;

/* loaded from: classes2.dex */
public class RtmpClient {

    /* renamed from: a */
    private long f27865a = 0;

    /* renamed from: b */
    private int f27866b = 10000;

    /* renamed from: c */
    private int f27867c = 10000;

    /* renamed from: net.butterflytv.rtmp_client.RtmpClient$a */
    /* loaded from: classes2.dex */
    public static class C7755a extends IOException {

        /* renamed from: a */
        public final int f27868a;

        public C7755a(int i) {
            super("RTMP error: " + i);
            this.f27868a = i;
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
    public void mo26412a() {
        nativeClose(this.f27865a);
        this.f27865a = 0L;
    }

    /* renamed from: b */
    public void mo26413b(String str, boolean z) {
        long nativeAlloc = nativeAlloc();
        this.f27865a = nativeAlloc;
        if (nativeAlloc != 0) {
            int nativeOpen = nativeOpen(str, z, nativeAlloc, this.f27866b, this.f27867c);
            if (nativeOpen == 0) {
                return;
            }
            this.f27865a = 0L;
            throw new C7755a(nativeOpen);
        }
        throw new C7755a(-2);
    }

    /* renamed from: c */
    public int mo26414c(byte[] bArr, int i, int i2) {
        int nativeRead = nativeRead(bArr, i, i2, this.f27865a);
        if (nativeRead >= 0 || nativeRead == -1) {
            return nativeRead;
        }
        throw new C7755a(nativeRead);
    }
}
