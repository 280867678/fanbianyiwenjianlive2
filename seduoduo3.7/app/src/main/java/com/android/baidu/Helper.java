package com.android.baidu;

/* loaded from: classes.dex */
public class Helper {
    public static native String getDevId();

    public static native String getHeader();

    public static native void init(String str, String str2);

    public static native byte[] makeRequest(String str);

    public static native String makeResponse(byte[] bArr);

    public static native String plainFile(String str);
}
