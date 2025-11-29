package com.zzbwuhan.beard;

/* loaded from: classes2.dex */
public class BCrypto {
    static {
        System.loadLibrary("bcrypto");
    }

    public static native int auth(String str, String str2);

    public static native long decodeKey(String str, int i);

    public static native byte[] decodeVideoBuf(byte[] bArr, int i, long j, int i2);

    public static native int decodeVideoBuf2(byte[] bArr, int i, long j, int i2);

    public static native void releaseKey(long j);
}
