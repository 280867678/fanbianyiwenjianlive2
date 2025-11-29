package p421f.p424c0;

import p421f.p441z.C7283c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.b */
/* loaded from: classes2.dex */
public class C7104b {
    /* renamed from: a */
    public static int m2202a(int i) {
        if (2 > i || 36 < i) {
            throw new IllegalArgumentException("radix " + i + " was not in valid range " + new C7283c(2, 36));
        }
        return i;
    }

    /* renamed from: b */
    public static final int m2201b(char c, int i) {
        return Character.digit((int) c, i);
    }

    /* renamed from: c */
    public static final boolean m2200c(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
