package p063c.p099g.p100a;

import java.util.Objects;

/* renamed from: c.g.a.m */
/* loaded from: classes.dex */
public final class C1490m {
    /* renamed from: a */
    public static void m7549a(Object... objArr) {
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m7550b(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m7551c(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: d */
    public static <T> T m7552d(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    /* renamed from: e */
    public static <T> T m7553e(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }
}
