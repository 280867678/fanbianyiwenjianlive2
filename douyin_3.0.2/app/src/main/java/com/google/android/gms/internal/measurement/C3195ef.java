package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ef */
/* loaded from: classes.dex */
public final class C3195ef {

    /* renamed from: b */
    public static final byte[] f20127b;

    /* renamed from: d */
    private static final ByteBuffer f20129d;

    /* renamed from: e */
    private static final AbstractC3163dh f20130e;

    /* renamed from: a */
    static final Charset f20126a = Charset.forName("UTF-8");

    /* renamed from: c */
    private static final Charset f20128c = Charset.forName("ISO-8859-1");

    /* renamed from: a */
    public static int m17960a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: a */
    public static int m17955a(boolean z) {
        return z ? 1231 : 1237;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m17958a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m17956a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public static boolean m17954a(byte[] bArr) {
        return C3277hc.m17596a(bArr);
    }

    /* renamed from: b */
    public static String m17953b(byte[] bArr) {
        return new String(bArr, f20126a);
    }

    /* renamed from: c */
    public static int m17952c(byte[] bArr) {
        int length = bArr.length;
        int a = m17961a(length, bArr, 0, length);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m17961a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        for (int i5 = i2; i5 < i2 + i3; i5++) {
            i4 = (i4 * 31) + bArr[i5];
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m17959a(AbstractC3228fl flVar) {
        if (!(flVar instanceof AbstractC3142cn)) {
            return false;
        }
        AbstractC3142cn cnVar = (AbstractC3142cn) flVar;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m17957a(Object obj, Object obj2) {
        return ((AbstractC3228fl) obj).mo17895aq().mo17903a((AbstractC3228fl) obj2).mo17900s();
    }

    static {
        byte[] bArr = new byte[0];
        f20127b = bArr;
        f20129d = ByteBuffer.wrap(bArr);
        byte[] bArr2 = f20127b;
        f20130e = AbstractC3163dh.m18087a(bArr2, 0, bArr2.length, false);
    }
}
