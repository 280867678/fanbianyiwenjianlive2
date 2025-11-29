package com.p401ta.utdid2.p402a.p403a;

/* renamed from: com.ta.utdid2.a.a.c */
/* loaded from: classes.dex */
public class C3821c {
    public static byte[] getBytes(int i) {
        byte[] bArr = {(byte) ((r3 >> 8) % 256), (byte) (r3 % 256), (byte) (r3 % 256), (byte) (i % 256)};
        int i2 = i >> 8;
        int i3 = i2 >> 8;
        return bArr;
    }
}
