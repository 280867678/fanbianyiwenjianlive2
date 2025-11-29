package com.seven.movie.commonres.utils;

import kotlin.UByte;

/* loaded from: classes10.dex */
public class BytesUtils {
    public static int byteArrayToInt(byte[] bArr) {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i += (bArr[i2] & UByte.MAX_VALUE) << ((3 - i2) * 8);
        }
        return i;
    }
}
