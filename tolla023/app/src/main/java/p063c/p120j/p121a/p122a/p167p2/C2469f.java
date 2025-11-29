package p063c.p120j.p121a.p122a.p167p2;

import android.text.TextUtils;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* renamed from: c.j.a.a.p2.f */
/* loaded from: classes.dex */
public final class C2469f {
    @Pure
    /* renamed from: a */
    public static void m18571a(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    @Pure
    /* renamed from: b */
    public static void m18570b(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    @Pure
    /* renamed from: c */
    public static int m18569c(int i, int i2, int i3) {
        if (i < i2 || i >= i3) {
            throw new IndexOutOfBoundsException();
        }
        return i;
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: d */
    public static String m18568d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException();
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: e */
    public static <T> T m18567e(T t) {
        Objects.requireNonNull(t);
        return t;
    }

    @Pure
    /* renamed from: f */
    public static void m18566f(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalStateException();
    }

    @Pure
    /* renamed from: g */
    public static void m18565g(boolean z, Object obj) {
        if (z) {
            return;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: h */
    public static <T> T m18564h(T t) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException();
    }

    @EnsuresNonNull({"#1"})
    @Pure
    /* renamed from: i */
    public static <T> T m18563i(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }
}
