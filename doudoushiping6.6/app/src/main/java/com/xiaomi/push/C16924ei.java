package com.xiaomi.push;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.GZIPInputStream;

/* renamed from: com.xiaomi.push.ei */
/* loaded from: classes5.dex */
public class C16924ei {

    /* renamed from: a */
    public static final byte[] f53166a = {80, 85, 83, 72};

    /* renamed from: b */
    private short f53167b;

    /* renamed from: c */
    private byte f53168c;

    /* renamed from: d */
    private int f53169d;

    /* renamed from: e */
    private byte[] f53170e;

    /* renamed from: com.xiaomi.push.ei$a */
    /* loaded from: classes5.dex */
    public static class C16925a {

        /* renamed from: a */
        public static final C16927c f53171a = new C16927c();

        /* renamed from: b */
        public static final C16928d f53172b = new C16928d();

        /* renamed from: a */
        public static byte[] m20686a(byte[] bArr) {
            return m20685a(bArr, f53172b);
        }

        /* renamed from: a */
        public static byte[] m20685a(byte[] bArr, AbstractC16926b bVar) {
            if (!C16924ei.m20688b(bArr)) {
                return bArr;
            }
            C16924ei a = C16924ei.m20691a(bArr);
            return (a.f53168c == 0 || a.f53168c != bVar.mo20684a()) ? a.f53170e : bVar.mo20683a(a.f53170e, a.f53169d);
        }
    }

    /* renamed from: com.xiaomi.push.ei$b */
    /* loaded from: classes5.dex */
    public interface AbstractC16926b {
        /* renamed from: a */
        byte mo20684a();

        /* renamed from: a */
        byte[] mo20683a(byte[] bArr, int i);
    }

    /* renamed from: com.xiaomi.push.ei$c */
    /* loaded from: classes5.dex */
    public static final class C16927c {
    }

    /* renamed from: com.xiaomi.push.ei$d */
    /* loaded from: classes5.dex */
    public static final class C16928d implements AbstractC16926b {
        @Override // com.xiaomi.push.C16924ei.AbstractC16926b
        /* renamed from: a */
        public byte mo20684a() {
            return (byte) 2;
        }

        @Override // com.xiaomi.push.C16924ei.AbstractC16926b
        /* renamed from: a */
        public byte[] mo20683a(byte[] bArr, int i) {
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

    protected C16924ei(byte b, int i, byte[] bArr) {
        this((short) 1, b, i, bArr);
    }

    protected C16924ei(short s, byte b, int i, byte[] bArr) {
        this.f53167b = (short) 1;
        this.f53167b = s;
        this.f53168c = b;
        this.f53169d = i;
        this.f53170e = bArr;
    }

    /* renamed from: a */
    public static C16924ei m20694a(byte b, int i, byte[] bArr) {
        return new C16924ei(b, i, bArr);
    }

    /* renamed from: a */
    public static C16924ei m20692a(short s, byte b, int i, byte[] bArr) {
        return new C16924ei(s, b, i, bArr);
    }

    /* renamed from: a */
    public static C16924ei m20691a(byte[] bArr) {
        if (!m20688b(bArr)) {
            return m20694a((byte) 0, bArr.length, bArr);
        }
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN);
        order.getInt();
        short s = order.getShort();
        byte b = order.get();
        int i = order.getInt();
        byte[] bArr2 = new byte[order.getInt()];
        order.get(bArr2);
        return m20692a(s, b, i, bArr2);
    }

    /* renamed from: a */
    public static boolean m20690a(byte[] bArr, byte[] bArr2, int i) {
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

    /* renamed from: b */
    public static boolean m20688b(byte[] bArr) {
        byte[] bArr2 = f53166a;
        return m20690a(bArr2, bArr, bArr2.length);
    }
}
