package com.p042a.p043a.p046c;

import java.util.Iterator;

/* renamed from: com.a.a.c.f */
/* loaded from: classes2.dex */
public final class C2249f {
    private C2249f() {
    }

    /* renamed from: com.a.a.c.f$b */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2251b implements Iterator<Integer> {
        /* renamed from: a */
        public abstract int mo68056a();

        /* renamed from: c */
        public Integer next() {
            return Integer.valueOf(mo68056a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    /* renamed from: com.a.a.c.f$c */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2252c implements Iterator<Long> {
        /* renamed from: a */
        public abstract long mo68005a();

        /* renamed from: c */
        public Long next() {
            return Long.valueOf(mo68005a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }

    /* renamed from: com.a.a.c.f$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2250a implements Iterator<Double> {
        /* renamed from: a */
        public abstract double mo68125a();

        /* renamed from: c */
        public Double next() {
            return Double.valueOf(mo68125a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }
}
