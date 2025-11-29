package com.qq.lib;

/* renamed from: com.qq.lib.EncryptUtil */
/* loaded from: classes.dex */
public class EncryptUtil {
    static {
        System.loadLibrary("sojm");
    }

    public static native String decrypt(String str, String str2);

    public static native String decryptHls(String str, String str2);

    public static native byte[] decryptImg2(byte[] bArr, int i, String str);

    public static native String encrypt(String str, String str2);
}
