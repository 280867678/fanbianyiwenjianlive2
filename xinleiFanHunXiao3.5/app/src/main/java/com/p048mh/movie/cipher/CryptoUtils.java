package com.p048mh.movie.cipher;

/* renamed from: com.mh.movie.cipher.CryptoUtils */
/* loaded from: classes8.dex */
public class CryptoUtils {
    private static boolean isLoadSo = false;

    public static native void checkSo();

    public static native long decodeImage(byte[] bArr);

    static {
        try {
            System.loadLibrary("ff-img");
            isLoadSo = true;
        } catch (Throwable th) {
            th.printStackTrace();
            isLoadSo = false;
        }
    }

    public static void loadSo() {
        try {
            checkSo();
            isLoadSo = true;
        } catch (Throwable th) {
            th.printStackTrace();
            isLoadSo = false;
        }
    }

    public static boolean isLoadSo() {
        return isLoadSo;
    }
}
