package com.tencent.qmsp.sdk.p045f;

import java.util.HashMap;

/* renamed from: com.tencent.qmsp.sdk.f.k */
/* loaded from: classes2.dex */
public class C3573k {

    /* renamed from: a */
    public static byte[] f10638a = {6, 120, -74, 67, 37, 123, 99, -11, 32, 48, -93, 65, 60, 58, 122, -8, 49, 117, -95, 83, 111};

    static {
        new HashMap();
    }

    /* renamed from: a */
    public static String m12111a(byte[] bArr) {
        byte[] bArr2 = {69, 16, -45, 32, 78, 91, 23, -99, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr3 = new byte[bArr.length];
        for (int i = 0; i < bArr.length; i++) {
            bArr3[i] = (byte) (bArr[i] ^ bArr2[i % 8]);
        }
        return new String(bArr3);
    }
}
