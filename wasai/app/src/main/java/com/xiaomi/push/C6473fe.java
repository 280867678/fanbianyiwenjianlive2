package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* renamed from: com.xiaomi.push.fe */
/* loaded from: classes2.dex */
public class C6473fe {

    /* renamed from: a */
    public static final byte[] f24596a = {80, 85, 83, 72};

    /* renamed from: a */
    private byte f24597a;

    /* renamed from: a */
    private int f24598a;

    /* renamed from: a */
    private short f24599a;

    /* renamed from: b */
    private byte[] f24600b;

    /* renamed from: com.xiaomi.push.fe$a */
    /* loaded from: classes2.dex */
    public static class C6474a {

        /* renamed from: a */
        public static final C6476c f24601a = new C6476c();

        /* renamed from: a */
        public static final C6477d f24602a = new C6477d();

        /* renamed from: a */
        public static byte[] m1898a(byte[] bArr) {
            return m1897a(bArr, f24602a);
        }

        /* renamed from: a */
        public static byte[] m1897a(byte[] bArr, AbstractC6475b bVar) {
            if (!C6473fe.m1900a(bArr)) {
                return bArr;
            }
            C6473fe a = C6473fe.m1901a(bArr);
            return (a.f24597a == 0 || a.f24597a != bVar.mo1896a()) ? a.f24600b : bVar.mo1895a(a.f24600b, a.f24598a);
        }
    }

    /* renamed from: com.xiaomi.push.fe$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6475b {
        /* renamed from: a */
        byte mo1896a();

        /* renamed from: a */
        byte[] mo1895a(byte[] bArr, int i);
    }

    /* renamed from: com.xiaomi.push.fe$c */
    /* loaded from: classes2.dex */
    public static final class C6476c {
    }

    /* renamed from: com.xiaomi.push.fe$d */
    /* loaded from: classes2.dex */
    public static final class C6477d implements AbstractC6475b {
        @Override // com.xiaomi.push.C6473fe.AbstractC6475b
        /* renamed from: a */
        public byte mo1896a() {
            return (byte) 2;
        }

        @Override // com.xiaomi.push.C6473fe.AbstractC6475b
        /* renamed from: a */
        public byte[] mo1895a(byte[] bArr, int i) {
            Throwable th;
            GZIPInputStream gZIPInputStream = null;
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(new ByteArrayInputStream(bArr), i);
                try {
                    byte[] bArr2 = new byte[i];
                    gZIPInputStream2.read(bArr2);
                    try {
                        gZIPInputStream2.close();
                    } catch (IOException unused) {
                    }
                    return bArr2;
                } catch (IOException unused2) {
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    return bArr;
                } catch (Throwable th2) {
                    th = th2;
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    protected C6473fe(byte b, int i, byte[] bArr) {
        this((short) 1, b, i, bArr);
    }

    protected C6473fe(short s, byte b, int i, byte[] bArr) {
        this.f24599a = (short) 1;
        this.f24599a = s;
        this.f24597a = b;
        this.f24598a = i;
        this.f24600b = bArr;
    }

    /* renamed from: a */
    public static C6473fe m1906a(byte b, int i, byte[] bArr) {
        return new C6473fe(b, i, bArr);
    }

    /* renamed from: a */
    public static C6473fe m1902a(short s, byte b, int i, byte[] bArr) {
        return new C6473fe(s, b, i, bArr);
    }

    /* renamed from: a */
    public static C6473fe m1901a(byte[] bArr) {
        if (!m1900a(bArr)) {
            return m1906a((byte) 0, bArr.length, bArr);
        }
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        order.getInt();
        short s = order.getShort();
        byte b = order.get();
        int i = order.getInt();
        byte[] bArr2 = new byte[order.getInt()];
        order.get(bArr2);
        return m1902a(s, b, i, bArr2);
    }

    /* renamed from: a */
    public static boolean m1900a(byte[] bArr) {
        byte[] bArr2 = f24596a;
        return m1899a(bArr2, bArr, bArr2.length);
    }

    /* renamed from: a */
    public static boolean m1899a(byte[] bArr, byte[] bArr2, int i) {
        if (bArr.length < i || bArr2.length < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
        }
        return true;
    }
}
