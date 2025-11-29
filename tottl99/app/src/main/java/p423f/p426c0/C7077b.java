package p423f.p426c0;

import p423f.p443z.C7256c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.b */
/* loaded from: classes2.dex */
public class C7077b {
    /* renamed from: a */
    public static int m30256a(int i) {
        if (2 > i || 36 < i) {
            throw new IllegalArgumentException("radix " + i + " was not in valid range " + new C7256c(2, 36));
        }
        return i;
    }

    /* renamed from: b */
    public static final int m30257b(char c, int i) {
        return Character.digit((int) c, i);
    }

    /* renamed from: c */
    public static final boolean m30258c(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
