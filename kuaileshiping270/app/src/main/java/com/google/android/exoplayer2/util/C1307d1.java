package com.google.android.exoplayer2.util;

import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.disklrucache.StrictLineReader;

/* renamed from: com.google.android.exoplayer2.util.d1 */
/* loaded from: classes3.dex */
public class C1307d1 {
    public static byte[] OooO00o = {71, 73, 70};
    public static byte[] OooO0O0 = {-1, ExifInterface.MARKER_SOI, -1};
    public static byte[] OooO0OO = {-119, 80, 78, 71, StrictLineReader.f90CR, 10, 26, 10};

    public static boolean OooO00o(byte[] bArr) {
        if (bArr.length <= 2) {
            return false;
        }
        byte[] bArr2 = OooO00o;
        return bArr2[0] == bArr[0] && bArr2[1] == bArr[1] && bArr2[2] == bArr[2];
    }

    public static boolean OooO0O0(byte[] bArr) {
        if (bArr.length <= 7) {
            return false;
        }
        byte[] bArr2 = OooO0O0;
        return bArr2[0] == bArr[0] && bArr2[1] == bArr[1] && bArr2[2] == bArr[2];
    }

    public static boolean OooO0OO(byte[] bArr) {
        if (bArr.length <= 7) {
            return false;
        }
        byte[] bArr2 = OooO0OO;
        return bArr2[1] == bArr[1] && bArr2[2] == bArr[2] && bArr2[3] == bArr[3] && bArr2[4] == bArr[4] && bArr2[5] == bArr[5] && bArr2[6] == bArr[6] && bArr2[7] == bArr[7];
    }

    public static byte[] OooO0Oo(byte[] bArr, int i, String str) {
        if (OooO0OO(bArr) || OooO00o(bArr) || OooO0O0(bArr)) {
            return bArr;
        }
        byte[] bArr2 = new byte[bArr.length];
        byte[] bytes = str.getBytes();
        for (int i2 = 0; i2 < i; i2++) {
            bArr2[i2] = (byte) (bArr[i2] ^ bytes[i2 % bytes.length]);
        }
        return bArr2;
    }
}
