package p392d.p393a.p400r.p402b;

import java.util.Objects;
import p392d.p393a.p399q.AbstractC6943c;

/* renamed from: d.a.r.b.b */
/* loaded from: classes2.dex */
public final class C6968b {

    /* renamed from: a */
    static final AbstractC6943c<Object, Object> f28797a = new C6969a();

    /* renamed from: d.a.r.b.b$a */
    /* loaded from: classes2.dex */
    static final class C6969a implements AbstractC6943c<Object, Object> {
        C6969a() {
        }
    }

    /* renamed from: a */
    public static int m2402a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m2401b(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    /* renamed from: c */
    public static boolean m2400c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: d */
    public static <T> T m2399d(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    /* renamed from: e */
    public static int m2398e(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
