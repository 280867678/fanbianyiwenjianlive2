package android.support.p025v4.p033f;

/* compiled from: Pools.java */
/* renamed from: android.support.v4.f.k */
/* loaded from: classes.dex */
public final class C0357k {

    /* compiled from: Pools.java */
    /* renamed from: android.support.v4.f.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC0358a<T> {
        /* renamed from: a */
        T mo11247a();

        /* renamed from: a */
        boolean mo11246a(T t);
    }

    /* compiled from: Pools.java */
    /* renamed from: android.support.v4.f.k$b */
    /* loaded from: classes.dex */
    public static class C0359b<T> implements AbstractC0358a<T> {

        /* renamed from: a */
        private final Object[] f2080a;

        /* renamed from: b */
        private int f2081b;

        public C0359b(int i) {
            if (i > 0) {
                this.f2080a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // android.support.p025v4.p033f.C0357k.AbstractC0358a
        /* renamed from: a */
        public T mo11247a() {
            int i = this.f2081b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f2080a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f2081b = i - 1;
            return t;
        }

        @Override // android.support.p025v4.p033f.C0357k.AbstractC0358a
        /* renamed from: a */
        public boolean mo11246a(T t) {
            if (!m24267b(t)) {
                int i = this.f2081b;
                Object[] objArr = this.f2080a;
                if (i >= objArr.length) {
                    return false;
                }
                objArr[i] = t;
                this.f2081b = i + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }

        /* renamed from: b */
        private boolean m24267b(T t) {
            for (int i = 0; i < this.f2081b; i++) {
                if (this.f2080a[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: Pools.java */
    /* renamed from: android.support.v4.f.k$c */
    /* loaded from: classes.dex */
    public static class C0360c<T> extends C0359b<T> {

        /* renamed from: a */
        private final Object f2082a = new Object();

        public C0360c(int i) {
            super(i);
        }

        @Override // android.support.p025v4.p033f.C0357k.C0359b, android.support.p025v4.p033f.C0357k.AbstractC0358a
        /* renamed from: a */
        public T mo11247a() {
            T t;
            synchronized (this.f2082a) {
                t = (T) super.mo11247a();
            }
            return t;
        }

        @Override // android.support.p025v4.p033f.C0357k.C0359b, android.support.p025v4.p033f.C0357k.AbstractC0358a
        /* renamed from: a */
        public boolean mo11246a(T t) {
            boolean a;
            synchronized (this.f2082a) {
                a = super.mo11246a(t);
            }
            return a;
        }
    }
}
