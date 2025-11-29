package p426f.p429c0;

import p426f.p446z.C7626c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.c0.b */
/* loaded from: classes2.dex */
public class C7446b {
    /* renamed from: a */
    public static int m2331a(int i) {
        if (2 > i || 36 < i) {
            throw new IllegalArgumentException("radix " + i + " was not in valid range " + new C7626c(2, 36));
        }
        return i;
    }

    /* renamed from: b */
    public static final int m2330b(char c, int i) {
        return Character.digit((int) c, i);
    }

    /* renamed from: c */
    public static final boolean m2329c(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }
}
