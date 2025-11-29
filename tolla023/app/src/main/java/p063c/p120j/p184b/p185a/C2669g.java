package p063c.p120j.p184b.p185a;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.j.b.a.g */
/* loaded from: classes.dex */
public final class C2669g {
    /* renamed from: a */
    private static String m17401a(int i, int i2, @NullableDecl String str) {
        if (i < 0) {
            return C2676j.m17374a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return C2676j.m17374a("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    /* renamed from: b */
    private static String m17400b(int i, int i2, @NullableDecl String str) {
        if (i < 0) {
            return C2676j.m17374a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return C2676j.m17374a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException("negative size: " + i2);
    }

    /* renamed from: c */
    private static String m17399c(int i, int i2, int i3) {
        return (i < 0 || i > i3) ? m17400b(i, i3, "start index") : (i2 < 0 || i2 > i3) ? m17400b(i2, i3, "end index") : C2676j.m17374a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }

    /* renamed from: d */
    public static void m17398d(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: e */
    public static void m17397e(boolean z, @NullableDecl Object obj) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    /* renamed from: f */
    public static void m17396f(boolean z, @NullableDecl String str, long j) {
        if (z) {
            return;
        }
        throw new IllegalArgumentException(C2676j.m17374a(str, Long.valueOf(j)));
    }

    @CanIgnoreReturnValue
    /* renamed from: g */
    public static int m17395g(int i, int i2) {
        return m17394h(i, i2, "index");
    }

    @CanIgnoreReturnValue
    /* renamed from: h */
    public static int m17394h(int i, int i2, @NullableDecl String str) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(m17401a(i, i2, str));
        }
        return i;
    }

    @CanIgnoreReturnValue
    @NonNullDecl
    /* renamed from: i */
    public static <T> T m17393i(@NonNullDecl T t) {
        Objects.requireNonNull(t);
        return t;
    }

    @CanIgnoreReturnValue
    /* renamed from: j */
    public static int m17392j(int i, int i2) {
        return m17391k(i, i2, "index");
    }

    @CanIgnoreReturnValue
    /* renamed from: k */
    public static int m17391k(int i, int i2, @NullableDecl String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(m17400b(i, i2, str));
        }
        return i;
    }

    /* renamed from: l */
    public static void m17390l(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(m17399c(i, i2, i3));
        }
    }

    /* renamed from: m */
    public static void m17389m(boolean z) {
        if (z) {
            return;
        }
        throw new IllegalStateException();
    }

    /* renamed from: n */
    public static void m17388n(boolean z, @NullableDecl Object obj) {
        if (z) {
            return;
        }
        throw new IllegalStateException(String.valueOf(obj));
    }
}
