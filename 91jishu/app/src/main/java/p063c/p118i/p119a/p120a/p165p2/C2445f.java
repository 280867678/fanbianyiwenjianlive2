package p063c.p118i.p119a.p120a.p165p2;

import android.text.TextUtils;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* renamed from: c.i.a.a.p2.f */
/* loaded from: classes.dex */
public final class C2445f {
    @Pure
    /* renamed from: a */
    public static void m17564a(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    @Pure
    /* renamed from: b */
    public static void m17563b(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @Pure
    /* renamed from: c */
    public static int m17562c(int i, int i2, int i3) {
        if (i < i2 || i >= i3) {
            throw new IndexOutOfBoundsException();
        }
        return i;
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: d */
    public static String m17561d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException();
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: e */
    public static <T> T m17560e(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    @Pure
    /* renamed from: f */
    public static void m17559f(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalStateException();
    }

    @Pure
    /* renamed from: g */
    public static void m17558g(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: h */
    public static <T> T m17557h(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException();
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: i */
    public static <T> T m17556i(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }
}
