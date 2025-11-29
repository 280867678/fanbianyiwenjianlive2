package com.io.liquidlink.p072g;

import java.nio.ByteOrder;

/* renamed from: com.io.liquidlink.g.c */
public class C2098c {
    /* renamed from: a */
    public static int m1897a(byte b, byte b2, byte b3, byte b4) {
        return ((b & 255) << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    /* renamed from: a */
    public static int m1898a(byte[] bArr, int i, ByteOrder byteOrder) {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            b = bArr[i + 3];
            b2 = bArr[i + 2];
            b3 = bArr[i + 1];
            b4 = bArr[i];
        } else {
            b = bArr[i];
            b2 = bArr[i + 1];
            b3 = bArr[i + 2];
            b4 = bArr[i + 3];
        }
        return m1897a(b, b2, b3, b4);
    }

    /* renamed from: a */
    public static long m1899a(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8) {
        return ((((long) m1897a(b, b2, b3, b4)) & -1) << 32) | (-1 & ((long) m1897a(b5, b6, b7, b8)));
    }

    /* renamed from: a */
    public static short m1900a(byte b, byte b2) {
        return (short) ((b << 8) | (b2 & 255));
    }

    /* renamed from: b */
    public static short m1901b(byte[] bArr, int i, ByteOrder byteOrder) {
        byte b;
        byte b2;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            b = bArr[i + 1];
            b2 = bArr[i];
        } else {
            b = bArr[i];
            b2 = bArr[i + 1];
        }
        return m1900a(b, b2);
    }

    /* renamed from: c */
    public static long m1902c(byte[] bArr, int i, ByteOrder byteOrder) {
        byte b;
        byte b2;
        byte b3;
        byte b4;
        byte b5;
        byte b6;
        byte b7;
        byte b8;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            b = bArr[i + 7];
            b2 = bArr[i + 6];
            b3 = bArr[i + 5];
            b4 = bArr[i + 4];
            b5 = bArr[i + 3];
            b6 = bArr[i + 2];
            b7 = bArr[i + 1];
            b8 = bArr[i];
        } else {
            b = bArr[i];
            b2 = bArr[i + 1];
            b3 = bArr[i + 2];
            b4 = bArr[i + 3];
            b5 = bArr[i + 4];
            b6 = bArr[i + 5];
            b7 = bArr[i + 6];
            b8 = bArr[i + 7];
        }
        return m1899a(b, b2, b3, b4, b5, b6, b7, b8);
    }
}
