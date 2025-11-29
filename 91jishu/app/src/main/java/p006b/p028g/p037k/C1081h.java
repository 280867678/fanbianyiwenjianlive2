package p006b.p028g.p037k;

import java.util.Objects;

/* renamed from: b.g.k.h */
/* loaded from: classes.dex */
public final class C1081h {
    /* renamed from: a */
    public static void m21853a(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    /* renamed from: b */
    public static int m21852b(int i) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: c */
    public static <T> T m21851c(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    /* renamed from: d */
    public static <T> T m21850d(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }
}
