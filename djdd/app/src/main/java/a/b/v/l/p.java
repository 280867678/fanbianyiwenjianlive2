package a.b.v.l;

import a.b.a.g0;
import a.b.a.h0;

/* compiled from: Pools.java */
/* loaded from: classes.dex */
public final class p {

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        @h0
        T a();

        boolean a(@g0 T t);
    }

    private p() {
    }

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    public static class c<T> extends b<T> {

        /* renamed from: c  reason: collision with root package name */
        private final Object f649c = new Object();

        public c(int i2) {
            super(i2);
        }

        @Override // a.b.v.l.p.b, a.b.v.l.p.a
        public T a() {
            T t;
            synchronized (this.f649c) {
                t = (T) super.a();
            }
            return t;
        }

        @Override // a.b.v.l.p.b, a.b.v.l.p.a
        public boolean a(@g0 T t) {
            boolean a2;
            synchronized (this.f649c) {
                a2 = super.a(t);
            }
            return a2;
        }
    }

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    public static class b<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Object[] f647a;

        /* renamed from: b  reason: collision with root package name */
        private int f648b;

        public b(int i2) {
            if (i2 > 0) {
                this.f647a = new Object[i2];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        private boolean b(@g0 T t) {
            for (int i2 = 0; i2 < this.f648b; i2++) {
                if (this.f647a[i2] == t) {
                    return true;
                }
            }
            return false;
        }

        @Override // a.b.v.l.p.a
        public T a() {
            int i2 = this.f648b;
            if (i2 <= 0) {
                return null;
            }
            int i3 = i2 - 1;
            Object[] objArr = this.f647a;
            T t = (T) objArr[i3];
            objArr[i3] = null;
            this.f648b = i2 - 1;
            return t;
        }

        @Override // a.b.v.l.p.a
        public boolean a(@g0 T t) {
            if (!b(t)) {
                int i2 = this.f648b;
                Object[] objArr = this.f647a;
                if (i2 >= objArr.length) {
                    return false;
                }
                objArr[i2] = t;
                this.f648b = i2 + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }
}
