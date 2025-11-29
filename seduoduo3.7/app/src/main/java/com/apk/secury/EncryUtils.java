package com.apk.secury;

/* loaded from: classes.dex */
public class EncryUtils {
    static {
        System.loadLibrary("ssl");
        System.loadLibrary("crypto");
        System.loadLibrary("opencv");
    }

    public static native byte[] getMediaStatus(byte[] bArr);
}
