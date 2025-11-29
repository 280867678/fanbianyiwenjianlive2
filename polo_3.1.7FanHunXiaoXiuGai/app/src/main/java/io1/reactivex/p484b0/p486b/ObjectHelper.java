package io1.reactivex.p484b0.p486b;

import io1.reactivex.functions.BiPredicate;

/* renamed from: f.a.b0.b.b */
/* loaded from: classes2.dex */
public final class ObjectHelper {

    /* compiled from: ObjectHelper.java */
    /* renamed from: f.a.b0.b.b$a */
    /* loaded from: classes2.dex */
    public static final class C6159a implements BiPredicate<Object, Object> {
    }

    static {
        new C6159a();
    }

    /* renamed from: a */
    public static int m698a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }

    /* renamed from: a */
    public static int m696a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j > j2 ? 1 : 0;
    }

    /* renamed from: a */
    public static <T> T m694a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public static boolean m695a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static int m697a(int i, String str) {
        if (i > 0) {
            return i;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i);
    }
}
