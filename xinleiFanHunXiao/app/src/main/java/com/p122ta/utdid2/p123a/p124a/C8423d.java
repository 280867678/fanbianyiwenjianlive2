package com.p122ta.utdid2.p123a.p124a;

/* renamed from: com.ta.utdid2.a.a.d */
/* loaded from: classes12.dex */
public class C8423d {
    public static byte[] getBytes(int i) {
        byte[] bArr = {(byte) ((r3 >> 8) % 256), (byte) (r3 % 256), (byte) (r3 % 256), (byte) (i % 256)};
        int i2 = i >> 8;
        int i3 = i2 >> 8;
        return bArr;
    }
}
