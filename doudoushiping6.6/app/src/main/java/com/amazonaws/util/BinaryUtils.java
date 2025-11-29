package com.amazonaws.util;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class BinaryUtils {

    /* renamed from: a */
    private static final int f9154a = 8;

    /* renamed from: b */
    private static final int f9155b = 16;

    /* renamed from: c */
    private static final int f9156c = 6;

    /* renamed from: a */
    public static String m61970a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b);
            if (hexString.length() == 1) {
                sb.append("0");
            } else if (hexString.length() == 8) {
                hexString = hexString.substring(6);
            }
            sb.append(hexString);
        }
        return StringUtils.m61888d(sb.toString());
    }

    /* renamed from: a */
    public static byte[] m61972a(String str) {
        byte[] bArr = new byte[(str.length() + 1) / 2];
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 2;
            i2++;
            bArr[i2] = (byte) Integer.parseInt(str.substring(i, i3), 16);
            i = i3;
        }
        return bArr;
    }

    /* renamed from: b */
    public static String m61967b(byte[] bArr) {
        return Base64.encodeAsString(bArr);
    }

    /* renamed from: b */
    public static byte[] m61969b(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str);
    }

    /* renamed from: a */
    public static InputStream m61971a(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return new ByteArrayInputStream(bArr);
    }

    /* renamed from: b */
    public static byte[] m61968b(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        if (byteBuffer.hasArray()) {
            return Arrays.copyOfRange(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.arrayOffset() + byteBuffer.limit());
        }
        ByteBuffer asReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        asReadOnlyBuffer.rewind();
        byte[] bArr = new byte[asReadOnlyBuffer.remaining()];
        asReadOnlyBuffer.get(bArr);
        return bArr;
    }
}
