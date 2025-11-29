package com.tencent.qmsp.sdk.f;

/* loaded from: classes2.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f6611a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String a(byte[] bArr) {
        if (!(bArr == null || bArr.length == 0)) {
            char[] cArr = new char[bArr.length * 2];
            for (int i2 = 0; i2 < bArr.length; i2++) {
                try {
                    byte b2 = bArr[i2];
                    int i3 = i2 * 2;
                    cArr[i3 + 1] = f6611a[b2 & 15];
                    cArr[i3 + 0] = f6611a[((byte) (b2 >>> 4)) & 15];
                } catch (Exception e2) {
                    g.a("Qp.b2h", 1, " === bytes2HexStr error === " + e2.toString());
                }
            }
            return new String(cArr);
        }
        return null;
    }
}
