package androidx.core.p029h;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: Pools.java */
/* renamed from: androidx.core.h.h */
/* loaded from: classes.dex */
public final class C0414h {

    /* compiled from: Pools.java */
    /* renamed from: androidx.core.h.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC0415a<T> {
        @Nullable
        /* renamed from: a */
        T mo24236a();

        /* renamed from: a */
        boolean mo24235a(@NonNull T t);
    }

    private C0414h() {
    }

    /* compiled from: Pools.java */
    /* renamed from: androidx.core.h.h$b */
    /* loaded from: classes.dex */
    public static class C0416b<T> implements AbstractC0415a<T> {

        /* renamed from: a */
        private final Object[] f3527a;

        /* renamed from: b */
        private int f3528b;

        public C0416b(int i) {
            if (i > 0) {
                this.f3527a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // androidx.core.p029h.C0414h.AbstractC0415a
        /* renamed from: a */
        public T mo24236a() {
            int i = this.f3528b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f3527a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f3528b = i - 1;
            return t;
        }

        @Override // androidx.core.p029h.C0414h.AbstractC0415a
        /* renamed from: a */
        public boolean mo24235a(@NonNull T t) {
            if (!m35568b(t)) {
                int i = this.f3528b;
                Object[] objArr = this.f3527a;
                if (i >= objArr.length) {
                    return false;
                }
                objArr[i] = t;
                this.f3528b = i + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }

        /* renamed from: b */
        private boolean m35568b(@NonNull T t) {
            for (int i = 0; i < this.f3528b; i++) {
                if (this.f3527a[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: Pools.java */
    /* renamed from: androidx.core.h.h$c */
    /* loaded from: classes.dex */
    public static class C0417c<T> extends C0416b<T> {

        /* renamed from: a */
        private final Object f3529a = new Object();

        public C0417c(int i) {
            super(i);
        }

        @Override // androidx.core.p029h.C0414h.C0416b, androidx.core.p029h.C0414h.AbstractC0415a
        /* renamed from: a */
        public T mo24236a() {
            T t;
            synchronized (this.f3529a) {
                t = (T) super.mo24236a();
            }
            return t;
        }

        @Override // androidx.core.p029h.C0414h.C0416b, androidx.core.p029h.C0414h.AbstractC0415a
        /* renamed from: a */
        public boolean mo24235a(@NonNull T t) {
            boolean a;
            synchronized (this.f3529a) {
                a = super.mo24235a(t);
            }
            return a;
        }
    }
}
