package com.fasterxml.jackson.databind.util;

import java.lang.reflect.Array;
import java.util.HashSet;

/* renamed from: com.fasterxml.jackson.databind.util.b */
/* loaded from: classes3.dex */
public final class C5092b {

    /* renamed from: a */
    private C5094a f15043a = null;

    /* renamed from: b */
    private C5095b f15044b = null;

    /* renamed from: c */
    private C5100g f15045c = null;

    /* renamed from: d */
    private C5098e f15046d = null;

    /* renamed from: e */
    private C5099f f15047e = null;

    /* renamed from: f */
    private C5097d f15048f = null;

    /* renamed from: g */
    private C5096c f15049g = null;

    /* renamed from: a */
    public C5094a m52840a() {
        if (this.f15043a == null) {
            this.f15043a = new C5094a();
        }
        return this.f15043a;
    }

    /* renamed from: b */
    public C5095b m52836b() {
        if (this.f15044b == null) {
            this.f15044b = new C5095b();
        }
        return this.f15044b;
    }

    /* renamed from: c */
    public C5100g m52835c() {
        if (this.f15045c == null) {
            this.f15045c = new C5100g();
        }
        return this.f15045c;
    }

    /* renamed from: d */
    public C5098e m52834d() {
        if (this.f15046d == null) {
            this.f15046d = new C5098e();
        }
        return this.f15046d;
    }

    /* renamed from: e */
    public C5099f m52833e() {
        if (this.f15047e == null) {
            this.f15047e = new C5099f();
        }
        return this.f15047e;
    }

    /* renamed from: f */
    public C5097d m52832f() {
        if (this.f15048f == null) {
            this.f15048f = new C5097d();
        }
        return this.f15048f;
    }

    /* renamed from: g */
    public C5096c m52831g() {
        if (this.f15049g == null) {
            this.f15049g = new C5096c();
        }
        return this.f15049g;
    }

    /* renamed from: com.fasterxml.jackson.databind.util.b$a */
    /* loaded from: classes4.dex */
    public static final class C5094a extends AbstractC5117p<boolean[]> {
        /* renamed from: a */
        public final boolean[] mo52700b(int i) {
            return new boolean[i];
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.b$b */
    /* loaded from: classes4.dex */
    public static final class C5095b extends AbstractC5117p<byte[]> {
        /* renamed from: a */
        public final byte[] mo52700b(int i) {
            return new byte[i];
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.b$g */
    /* loaded from: classes4.dex */
    public static final class C5100g extends AbstractC5117p<short[]> {
        /* renamed from: a */
        public final short[] mo52700b(int i) {
            return new short[i];
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.b$e */
    /* loaded from: classes4.dex */
    public static final class C5098e extends AbstractC5117p<int[]> {
        /* renamed from: a */
        public final int[] mo52700b(int i) {
            return new int[i];
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.b$f */
    /* loaded from: classes4.dex */
    public static final class C5099f extends AbstractC5117p<long[]> {
        /* renamed from: a */
        public final long[] mo52700b(int i) {
            return new long[i];
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.b$d */
    /* loaded from: classes4.dex */
    public static final class C5097d extends AbstractC5117p<float[]> {
        /* renamed from: a */
        public final float[] mo52700b(int i) {
            return new float[i];
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.util.b$c */
    /* loaded from: classes4.dex */
    public static final class C5096c extends AbstractC5117p<double[]> {
        /* renamed from: a */
        public final double[] mo52700b(int i) {
            return new double[i];
        }
    }

    /* renamed from: a */
    public static Object m52839a(final Object obj) {
        final int length = Array.getLength(obj);
        final Class<?> cls = obj.getClass();
        return new Object() { // from class: com.fasterxml.jackson.databind.util.b.1
            public boolean equals(Object obj2) {
                if (obj2 == this) {
                    return true;
                }
                if (!(C5105g.m52795a(obj2, (Class<?>) cls) && Array.getLength(obj2) == length)) {
                    return false;
                }
                for (int i = 0; i < length; i++) {
                    Object obj3 = Array.get(obj, i);
                    Object obj4 = Array.get(obj2, i);
                    if (!(obj3 == obj4 || obj3 == null || obj3.equals(obj4))) {
                        return false;
                    }
                }
                return true;
            }
        };
    }

    /* renamed from: a */
    public static <T> HashSet<T> m52838a(T[] tArr) {
        if (tArr == null) {
            return new HashSet<>();
        }
        HashSet<T> hashSet = new HashSet<>(tArr.length);
        for (T t : tArr) {
            hashSet.add(t);
        }
        return hashSet;
    }

    /* renamed from: a */
    public static <T> T[] m52837a(T[] tArr, T t) {
        int length = tArr.length;
        for (int i = 0; i < length; i++) {
            if (tArr[i] == t) {
                if (i == 0) {
                    return tArr;
                } else {
                    T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), length));
                    System.arraycopy(tArr, 0, tArr2, 1, i);
                    tArr2[0] = t;
                    int i2 = i + 1;
                    int i3 = length - i2;
                    if (i3 > 0) {
                        System.arraycopy(tArr, i2, tArr2, i2, i3);
                    }
                    return tArr2;
                }
            }
        }
        T[] tArr3 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), length + 1));
        if (length > 0) {
            System.arraycopy(tArr, 0, tArr3, 1, length);
        }
        tArr3[0] = t;
        return tArr3;
    }
}
