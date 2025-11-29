package p063c.p099g.p100a;

import java.util.Objects;

/* renamed from: c.g.a.m */
/* loaded from: classes.dex */
public final class C1508m {
    /* renamed from: a */
    public static void m20505a(Object... objArr) {
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m20504b(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static void m20503c(boolean z, String str) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    /* renamed from: d */
    public static <T> T m20502d(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    /* renamed from: e */
    public static <T> T m20501e(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }
}
