package p397d.p398a.p405r.p407b;

import java.util.Objects;
import p397d.p398a.p404q.AbstractC7285c;

/* renamed from: d.a.r.b.b */
/* loaded from: classes2.dex */
public final class C7310b {

    /* renamed from: a */
    static final AbstractC7285c<Object, Object> f29555a = new C7311a();

    /* renamed from: d.a.r.b.b$a */
    /* loaded from: classes2.dex */
    static final class C7311a implements AbstractC7285c<Object, Object> {
        C7311a() {
        }
    }

    /* renamed from: a */
    public static int m2531a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m2530b(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    /* renamed from: c */
    public static boolean m2529c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: d */
    public static <T> T m2528d(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    /* renamed from: e */
    public static int m2527e(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
