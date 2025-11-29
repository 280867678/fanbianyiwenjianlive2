package com.p117c.p118a;

import com.umeng.commonsdk.proguard.C16075n;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import org.eclipse.jetty.util.C20975u;

/* renamed from: com.c.a.g */
/* loaded from: classes2.dex */
public final class C3928g {
    /* renamed from: a */
    public static int m57283a(byte b) {
        return b < 0 ? b + 256 : b;
    }

    /* renamed from: a */
    public static long m57282a(ByteBuffer byteBuffer) {
        return (m57276f(byteBuffer) << 24) + (m57276f(byteBuffer) << 16) + (m57276f(byteBuffer) << 8) + (m57276f(byteBuffer) << 0);
    }

    /* renamed from: b */
    public static long m57280b(ByteBuffer byteBuffer) {
        long j = byteBuffer.getInt();
        return j < 0 ? j + 4294967296L : j;
    }

    /* renamed from: c */
    public static int m57279c(ByteBuffer byteBuffer) {
        return (m57278d(byteBuffer) << 8) + 0 + m57283a(byteBuffer.get());
    }

    /* renamed from: d */
    public static int m57278d(ByteBuffer byteBuffer) {
        return (m57283a(byteBuffer.get()) << 8) + 0 + m57283a(byteBuffer.get());
    }

    /* renamed from: e */
    public static int m57277e(ByteBuffer byteBuffer) {
        return m57283a(byteBuffer.get()) + 0 + (m57283a(byteBuffer.get()) << 8);
    }

    /* renamed from: f */
    public static int m57276f(ByteBuffer byteBuffer) {
        return m57283a(byteBuffer.get());
    }

    /* renamed from: g */
    public static String m57275g(ByteBuffer byteBuffer) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            byte b = byteBuffer.get();
            if (b == 0) {
                return C3933l.m57247a(byteArrayOutputStream.toByteArray());
            }
            byteArrayOutputStream.write(b);
        }
    }

    /* renamed from: a */
    public static String m57281a(ByteBuffer byteBuffer, int i) {
        byte[] bArr = new byte[i];
        byteBuffer.get(bArr);
        return C3933l.m57247a(bArr);
    }

    /* renamed from: h */
    public static long m57274h(ByteBuffer byteBuffer) {
        long b = (m57280b(byteBuffer) << 32) + 0;
        if (b >= 0) {
            return b + m57280b(byteBuffer);
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }

    /* renamed from: i */
    public static double m57273i(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        double d = 0 | ((bArr[0] << 24) & (-16777216)) | ((bArr[1] << C16075n.f50007n) & 16711680) | ((bArr[2] << 8) & 65280) | (bArr[3] & 255);
        Double.isNaN(d);
        return d / 65536.0d;
    }

    /* renamed from: j */
    public static double m57272j(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        double d = 0 | ((bArr[0] << 24) & (-16777216)) | ((bArr[1] << C16075n.f50007n) & 16711680) | ((bArr[2] << 8) & 65280) | (bArr[3] & 255);
        Double.isNaN(d);
        return d / 1.073741824E9d;
    }

    /* renamed from: k */
    public static float m57271k(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        return ((short) (((short) (0 | ((bArr[0] << 8) & 65280))) | (bArr[1] & 255))) / 256.0f;
    }

    /* renamed from: l */
    public static String m57270l(ByteBuffer byteBuffer) {
        int d = m57278d(byteBuffer);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            sb.append((char) (((d >> ((2 - i) * 5)) & 31) + 96));
        }
        return sb.toString();
    }

    /* renamed from: m */
    public static String m57269m(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        try {
            return new String(bArr, C20975u.f65395d);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: n */
    public static long m57268n(ByteBuffer byteBuffer) {
        long d = m57278d(byteBuffer) << 32;
        if (d >= 0) {
            return d + m57280b(byteBuffer);
        }
        throw new RuntimeException("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
    }
}
