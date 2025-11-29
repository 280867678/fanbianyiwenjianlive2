package com.tencent.qmsp.sdk.p045f;

/* renamed from: com.tencent.qmsp.sdk.f.e */
/* loaded from: classes2.dex */
public class C3567e {

    /* renamed from: a */
    public static final char[] f10628a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a */
    public static String m12126a(byte[] bArr) {
        if (!(bArr == null || bArr.length == 0)) {
            char[] cArr = new char[bArr.length * 2];
            for (int i = 0; i < bArr.length; i++) {
                try {
                    byte b = bArr[i];
                    int i2 = i * 2;
                    cArr[i2 + 1] = f10628a[b & 15];
                    cArr[i2 + 0] = f10628a[((byte) (b >>> 4)) & 15];
                } catch (Exception e) {
                    C3569g.m12123a("Qp.b2h", 1, " === bytes2HexStr error === " + e.toString());
                }
            }
            return new String(cArr);
        }
        return null;
    }
}
