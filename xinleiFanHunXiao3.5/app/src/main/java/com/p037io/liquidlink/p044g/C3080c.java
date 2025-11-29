package com.p037io.liquidlink.p044g;

import java.nio.ByteOrder;
import kotlin.UByte;

/* renamed from: com.io.liquidlink.g.c */
/* loaded from: classes7.dex */
public class C3080c {
    /* renamed from: a */
    public static int m1354a(byte b, byte b2, byte b3, byte b4) {
        return ((b & UByte.MAX_VALUE) << 24) | ((b2 & UByte.MAX_VALUE) << 16) | ((b3 & UByte.MAX_VALUE) << 8) | (b4 & UByte.MAX_VALUE);
    }

    /* renamed from: a */
    public static int m1352a(byte[] bArr, int i, ByteOrder byteOrder) {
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
        return m1354a(b, b2, b3, b4);
    }

    /* renamed from: a */
    public static long m1353a(byte b, byte b2, byte b3, byte b4, byte b5, byte b6, byte b7, byte b8) {
        return ((m1354a(b, b2, b3, b4) & (-1)) << 32) | ((-1) & m1354a(b5, b6, b7, b8));
    }

    /* renamed from: a */
    public static short m1355a(byte b, byte b2) {
        return (short) ((b << 8) | (b2 & UByte.MAX_VALUE));
    }

    /* renamed from: b */
    public static short m1351b(byte[] bArr, int i, ByteOrder byteOrder) {
        byte b;
        byte b2;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            b = bArr[i + 1];
            b2 = bArr[i];
        } else {
            b = bArr[i];
            b2 = bArr[i + 1];
        }
        return m1355a(b, b2);
    }

    /* renamed from: c */
    public static long m1350c(byte[] bArr, int i, ByteOrder byteOrder) {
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
        return m1353a(b, b2, b3, b4, b5, b6, b7, b8);
    }
}
