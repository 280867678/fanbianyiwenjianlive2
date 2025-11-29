package defpackage;

/* compiled from: Pinyin.java */
/* renamed from: j9  reason: default package */
/* loaded from: classes.dex */
public final class j9 {
    private static int a(char c) {
        int i = c - 19968;
        if (i >= 0 && i < 7000) {
            return a(k9.a, k9.b, i);
        }
        if (7000 > i || i >= 14000) {
            return a(m9.a, m9.b, i - 14000);
        }
        return a(l9.a, l9.b, i - 7000);
    }

    public static boolean b(char c) {
        return (19968 <= c && c <= 40869 && a(c) > 0) || 12295 == c;
    }

    public static String c(char c) {
        if (b(c)) {
            return c == 12295 ? "LING" : n9.b[a(c)];
        }
        return String.valueOf(c);
    }

    private static short a(byte[] bArr, byte[] bArr2, int i) {
        int i2 = i % 8;
        short s = (short) (bArr2[i] & 255);
        return (bArr[i / 8] & n9.a[i2]) != 0 ? (short) (s | 256) : s;
    }
}
