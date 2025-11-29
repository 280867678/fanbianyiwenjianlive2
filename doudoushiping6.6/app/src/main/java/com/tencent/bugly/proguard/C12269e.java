package com.tencent.bugly.proguard;

import com.umeng.commonsdk.proguard.C16075n;

/* renamed from: com.tencent.bugly.proguard.e */
/* loaded from: classes5.dex */
public final class C12269e {

    /* renamed from: a */
    private static final char[] f41832a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static String m30741a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            byte b = bArr[i];
            int i2 = i * 2;
            char[] cArr2 = f41832a;
            cArr[i2 + 1] = cArr2[b & C16075n.f50006m];
            cArr[i2] = cArr2[((byte) (b >>> 4)) & C16075n.f50006m];
        }
        return new String(cArr);
    }
}
