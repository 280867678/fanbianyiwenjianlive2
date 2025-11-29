package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.5.0 */
/* loaded from: classes.dex */
public final class zzhx {

    /* renamed from: a */
    public static final Charset f20664a = Charset.forName("UTF-8");

    /* renamed from: b */
    public static final Charset f20665b = Charset.forName("ISO-8859-1");

    /* renamed from: c */
    public static final byte[] f20666c;

    /* renamed from: d */
    public static final ByteBuffer f20667d;

    /* renamed from: e */
    public static final zzgy f20668e;

    static {
        byte[] bArr = new byte[0];
        f20666c = bArr;
        f20667d = ByteBuffer.wrap(bArr);
        byte[] bArr2 = f20666c;
        f20668e = zzgy.m23762a(bArr2, 0, bArr2.length, false);
    }

    /* renamed from: a */
    public static int m23545a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: a */
    public static int m23540a(boolean z) {
        return z ? 1231 : 1237;
    }

    /* renamed from: a */
    public static <T> T m23543a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* renamed from: b */
    public static String m23538b(byte[] bArr) {
        return new String(bArr, f20664a);
    }

    /* renamed from: c */
    public static int m23537c(byte[] bArr) {
        int length = bArr.length;
        int a = m23546a(length, bArr, 0, length);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    /* renamed from: a */
    public static <T> T m23541a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public static boolean m23539a(byte[] bArr) {
        return zzkw.m23167a(bArr);
    }

    /* renamed from: a */
    public static int m23546a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        for (int i5 = i2; i5 < i2 + i3; i5++) {
            i4 = (i4 * 31) + bArr[i5];
        }
        return i4;
    }

    /* renamed from: a */
    public static boolean m23544a(zzjg zzjgVar) {
        if (!(zzjgVar instanceof zzge)) {
            return false;
        }
        zzge zzgeVar = (zzge) zzjgVar;
        return false;
    }

    /* renamed from: a */
    public static Object m23542a(Object obj, Object obj2) {
        return ((zzjg) obj).mo23463f().mo23470a((zzjg) obj2).mo23471B();
    }
}
