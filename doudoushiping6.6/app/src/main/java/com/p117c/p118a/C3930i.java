package com.p117c.p118a;

import java.nio.ByteBuffer;

/* renamed from: com.c.a.i */
/* loaded from: classes2.dex */
public final class C3930i {

    /* renamed from: a */
    static final /* synthetic */ boolean f11585a = !C3930i.class.desiredAssertionStatus();

    /* renamed from: a */
    public static void m57264a(ByteBuffer byteBuffer, long j) {
        if (f11585a || j >= 0) {
            byteBuffer.putLong(j);
            return;
        }
        throw new AssertionError("The given long is negative");
    }

    /* renamed from: b */
    public static void m57260b(ByteBuffer byteBuffer, long j) {
        if (f11585a || (j >= 0 && j <= 4294967296L)) {
            byteBuffer.putInt((int) j);
            return;
        }
        throw new AssertionError("The given long is not in the range of uint32 (" + j + ")");
    }

    /* renamed from: c */
    public static void m57256c(ByteBuffer byteBuffer, long j) {
        if (f11585a || (j >= 0 && j <= 4294967296L)) {
            m57257c(byteBuffer, ((int) j) & 65535);
            m57257c(byteBuffer, (int) ((j >> 16) & 65535));
            return;
        }
        throw new AssertionError("The given long is not in the range of uint32 (" + j + ")");
    }

    /* renamed from: a */
    public static void m57265a(ByteBuffer byteBuffer, int i) {
        int i2 = i & 16777215;
        m57261b(byteBuffer, i2 >> 8);
        m57254d(byteBuffer, i2);
    }

    /* renamed from: d */
    public static void m57253d(ByteBuffer byteBuffer, long j) {
        long j2 = j & 281474976710655L;
        m57261b(byteBuffer, (int) (j2 >> 32));
        m57260b(byteBuffer, j2 & 4294967295L);
    }

    /* renamed from: b */
    public static void m57261b(ByteBuffer byteBuffer, int i) {
        int i2 = i & 65535;
        m57254d(byteBuffer, i2 >> 8);
        m57254d(byteBuffer, i2 & 255);
    }

    /* renamed from: c */
    public static void m57257c(ByteBuffer byteBuffer, int i) {
        int i2 = i & 65535;
        m57254d(byteBuffer, i2 & 255);
        m57254d(byteBuffer, i2 >> 8);
    }

    /* renamed from: d */
    public static void m57254d(ByteBuffer byteBuffer, int i) {
        byteBuffer.put((byte) (i & 255));
    }

    /* renamed from: a */
    public static void m57266a(ByteBuffer byteBuffer, double d) {
        int i = (int) (d * 65536.0d);
        byteBuffer.put((byte) (((-16777216) & i) >> 24));
        byteBuffer.put((byte) ((16711680 & i) >> 16));
        byteBuffer.put((byte) ((65280 & i) >> 8));
        byteBuffer.put((byte) (i & 255));
    }

    /* renamed from: b */
    public static void m57262b(ByteBuffer byteBuffer, double d) {
        int i = (int) (d * 1.073741824E9d);
        byteBuffer.put((byte) (((-16777216) & i) >> 24));
        byteBuffer.put((byte) ((16711680 & i) >> 16));
        byteBuffer.put((byte) ((65280 & i) >> 8));
        byteBuffer.put((byte) (i & 255));
    }

    /* renamed from: c */
    public static void m57258c(ByteBuffer byteBuffer, double d) {
        short s = (short) (d * 256.0d);
        byteBuffer.put((byte) ((65280 & s) >> 8));
        byteBuffer.put((byte) (s & 255));
    }

    /* renamed from: a */
    public static void m57263a(ByteBuffer byteBuffer, String str) {
        if (str.getBytes().length == 3) {
            int i = 0;
            for (int i2 = 0; i2 < 3; i2++) {
                i += (str.getBytes()[i2] - 96) << ((2 - i2) * 5);
            }
            m57261b(byteBuffer, i);
            return;
        }
        throw new IllegalArgumentException("\"" + str + "\" language string isn't exactly 3 characters long!");
    }

    /* renamed from: b */
    public static void m57259b(ByteBuffer byteBuffer, String str) {
        byte[] a = C3933l.m57248a(str);
        if (f11585a || a.length < 255) {
            m57254d(byteBuffer, a.length);
            byteBuffer.put(a);
            return;
        }
        throw new AssertionError();
    }

    /* renamed from: c */
    public static void m57255c(ByteBuffer byteBuffer, String str) {
        byteBuffer.put(C3933l.m57248a(str));
        m57254d(byteBuffer, 0);
    }

    /* renamed from: d */
    public static void m57252d(ByteBuffer byteBuffer, String str) {
        byteBuffer.put(C3933l.m57248a(str));
        m57254d(byteBuffer, 0);
    }
}
