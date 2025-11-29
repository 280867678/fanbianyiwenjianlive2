package p393d.p394a.p401r.p403b;

import java.util.Objects;
import p393d.p394a.p400q.AbstractC6916c;

/* renamed from: d.a.r.b.b */
/* loaded from: classes2.dex */
public final class C6941b {

    /* renamed from: a */
    static final AbstractC6916c<Object, Object> f25948a = new C6942a();

    /* renamed from: d.a.r.b.b$a */
    /* loaded from: classes2.dex */
    static final class C6942a implements AbstractC6916c<Object, Object> {
        C6942a() {
        }
    }

    /* renamed from: a */
    public static int m29979a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: b */
    public static int m29980b(long j, long j2) {
        int i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    /* renamed from: c */
    public static boolean m29981c(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: d */
    public static <T> T m29982d(T t, String str) {
        Objects.requireNonNull(t, str);
        return t;
    }

    /* renamed from: e */
    public static int m29983e(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
