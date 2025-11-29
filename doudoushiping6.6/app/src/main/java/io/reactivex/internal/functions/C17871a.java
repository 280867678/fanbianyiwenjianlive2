package io.reactivex.internal.functions;

import io.reactivex.p468c.AbstractC17770d;

/* renamed from: io.reactivex.internal.functions.a */
/* loaded from: classes3.dex */
public final class C17871a {

    /* renamed from: a */
    static final AbstractC17770d<Object, Object> f56507a = new C17872a();

    /* renamed from: a */
    public static int m16937a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m16935a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j > j2 ? 1 : 0;
    }

    private C17871a() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T> T m16931a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public static boolean m16932a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static int m16933a(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: a */
    public static <T> AbstractC17770d<T, T> m16938a() {
        return (AbstractC17770d<T, T>) f56507a;
    }

    /* renamed from: a */
    public static int m16936a(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }

    /* renamed from: a */
    public static long m16934a(long j, String str) {
        if (j > 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + j);
    }

    /* renamed from: io.reactivex.internal.functions.a$a */
    /* loaded from: classes3.dex */
    static final class C17872a implements AbstractC17770d<Object, Object> {
        C17872a() {
        }

        @Override // io.reactivex.p468c.AbstractC17770d
        /* renamed from: a */
        public boolean mo16929a(Object obj, Object obj2) {
            return C17871a.m16932a(obj, obj2);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static long m16930b(long j, String str) {
        throw new InternalError("Null check on a primitive: " + str);
    }
}
