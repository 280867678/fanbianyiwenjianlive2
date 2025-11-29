package com.ta.utdid2.a.a;

public class d {
    public static byte[] getBytes(int i) {
        byte[] bArr = new byte[4];
        bArr[3] = (byte) (i % 256);
        i >>= 8;
        bArr[2] = (byte) (i % 256);
        i >>= 8;
        bArr[1] = (byte) (i % 256);
        bArr[0] = (byte) ((i >> 8) % 256);
        return bArr;
    }
}
