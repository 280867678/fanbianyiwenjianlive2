package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* compiled from: com.google.android.gms:play-services-measurement-base@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.ef */
/* loaded from: classes.dex */
public final class C3558ef {

    /* renamed from: b */
    public static final byte[] f22153b;

    /* renamed from: d */
    private static final ByteBuffer f22155d;

    /* renamed from: e */
    private static final AbstractC3526dh f22156e;

    /* renamed from: a */
    static final Charset f22152a = Charset.forName("UTF-8");

    /* renamed from: c */
    private static final Charset f22154c = Charset.forName("ISO-8859-1");

    /* renamed from: a */
    public static int m20545a(long j) {
        return (int) (j ^ (j >>> 32));
    }

    /* renamed from: a */
    public static int m20540a(boolean z) {
        return z ? 1231 : 1237;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m20543a(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> T m20541a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public static boolean m20539a(byte[] bArr) {
        return C3640hc.m20181a(bArr);
    }

    /* renamed from: b */
    public static String m20538b(byte[] bArr) {
        return new String(bArr, f22152a);
    }

    /* renamed from: c */
    public static int m20537c(byte[] bArr) {
        int length = bArr.length;
        int a = m20546a(length, bArr, 0, length);
        if (a == 0) {
            return 1;
        }
        return a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static int m20546a(int i, byte[] bArr, int i2, int i3) {
        int i4 = i;
        for (int i5 = i2; i5 < i2 + i3; i5++) {
            i4 = (i4 * 31) + bArr[i5];
        }
        return i4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static boolean m20544a(AbstractC3591fl flVar) {
        if (!(flVar instanceof AbstractC3505cn)) {
            return false;
        }
        AbstractC3505cn cnVar = (AbstractC3505cn) flVar;
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m20542a(Object obj, Object obj2) {
        return ((AbstractC3591fl) obj).mo20480aq().mo20488a((AbstractC3591fl) obj2).mo20485s();
    }

    static {
        byte[] bArr = new byte[0];
        f22153b = bArr;
        f22155d = ByteBuffer.wrap(bArr);
        byte[] bArr2 = f22153b;
        f22156e = AbstractC3526dh.m20672a(bArr2, 0, bArr2.length, false);
    }
}
