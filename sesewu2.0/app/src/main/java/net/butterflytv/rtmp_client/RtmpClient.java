package net.butterflytv.rtmp_client;

import java.io.IOException;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class RtmpClient {

    /* renamed from: a */
    public long f5001a = 0;

    /* renamed from: net.butterflytv.rtmp_client.RtmpClient$a */
    /* loaded from: classes.dex */
    public static class C0801a extends IOException {
        public final int errorCode;

        public C0801a(int i) {
            super(outline.m3595w("RTMP error: ", i));
            this.errorCode = i;
        }
    }

    static {
        System.loadLibrary("rtmp-jni");
    }

    public final native long nativeAlloc();

    public final native void nativeClose(long j);

    public final native int nativeOpen(String str, boolean z, long j, int i, int i2);

    public final native int nativeRead(byte[] bArr, int i, int i2, long j);
}
