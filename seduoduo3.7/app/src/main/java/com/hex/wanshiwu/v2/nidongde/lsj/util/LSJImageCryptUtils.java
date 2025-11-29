package com.hex.wanshiwu.v2.nidongde.lsj.util;

import android.util.Log;

/* renamed from: com.hex.wanshiwu.v2.nidongde.lsj.util.LSJImageCryptUtils */
/* loaded from: classes2.dex */
public class LSJImageCryptUtils {

    /* renamed from: c */
    public static byte[] f30583c = {89, 80, 78, 71, 13, 10, 26, 10};

    /* renamed from: b */
    public static byte[] f30582b = {-1, -40, -1};

    /* renamed from: a */
    public static byte[] f30581a = {71, 73, 70};

    /* renamed from: a */
    public static boolean m12459a(byte[] bArr) {
        if (bArr.length <= 2) {
            return false;
        }
        byte[] bArr2 = f30581a;
        return bArr2[0] == bArr[0] && bArr2[1] == bArr[1] && bArr2[2] == bArr[2];
    }

    /* renamed from: b */
    public static boolean m12457b(byte[] bArr) {
        if (bArr.length <= 7) {
            return false;
        }
        byte[] bArr2 = f30582b;
        return bArr2[0] == bArr[0] && bArr2[1] == bArr[1] && bArr2[2] == bArr[2];
    }

    /* renamed from: c */
    public static boolean m12456c(byte[] bArr) {
        if (bArr.length <= 7) {
            return false;
        }
        byte[] bArr2 = f30583c;
        return bArr2[1] == bArr[1] && bArr2[2] == bArr[2] && bArr2[3] == bArr[3] && bArr2[4] == bArr[4] && bArr2[5] == bArr[5] && bArr2[6] == bArr[6] && bArr2[7] == bArr[7];
    }

    /* renamed from: a */
    public static byte[] m12458a(byte[] bArr, int i, String str) {
        if (m12456c(bArr)) {
            Log.e("解密--->", "---->png");
            return bArr;
        } else if (m12459a(bArr)) {
            Log.e("解密--->", "---->gif");
            return bArr;
        } else if (m12457b(bArr)) {
            Log.e("解密--->", "---->jpg");
            return bArr;
        } else {
            byte[] bArr2 = new byte[bArr.length];
            byte[] bytes = str.getBytes();
            for (int i2 = 0; i2 < i; i2++) {
                bArr2[i2] = (byte) (bArr[i2] ^ bytes[i2 % bytes.length]);
            }
            return bArr2;
        }
    }
}
