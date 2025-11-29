package androidx.core.p032h;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: Pools.java */
/* renamed from: androidx.core.h.h */
/* loaded from: classes.dex */
public final class C0534h {

    /* compiled from: Pools.java */
    /* renamed from: androidx.core.h.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC0535a<T> {
        @Nullable
        /* renamed from: a */
        T mo27369a();

        /* renamed from: a */
        boolean mo27368a(@NonNull T t);
    }

    private C0534h() {
    }

    /* compiled from: Pools.java */
    /* renamed from: androidx.core.h.h$b */
    /* loaded from: classes.dex */
    public static class C0536b<T> implements AbstractC0535a<T> {

        /* renamed from: a */
        private final Object[] f4901a;

        /* renamed from: b */
        private int f4902b;

        public C0536b(int i) {
            if (i > 0) {
                this.f4901a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // androidx.core.p032h.C0534h.AbstractC0535a
        /* renamed from: a */
        public T mo27369a() {
            int i = this.f4902b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f4901a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f4902b = i - 1;
            return t;
        }

        @Override // androidx.core.p032h.C0534h.AbstractC0535a
        /* renamed from: a */
        public boolean mo27368a(@NonNull T t) {
            if (!m39343b(t)) {
                int i = this.f4902b;
                Object[] objArr = this.f4901a;
                if (i >= objArr.length) {
                    return false;
                }
                objArr[i] = t;
                this.f4902b = i + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }

        /* renamed from: b */
        private boolean m39343b(@NonNull T t) {
            for (int i = 0; i < this.f4902b; i++) {
                if (this.f4901a[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: Pools.java */
    /* renamed from: androidx.core.h.h$c */
    /* loaded from: classes.dex */
    public static class C0537c<T> extends C0536b<T> {

        /* renamed from: a */
        private final Object f4903a = new Object();

        public C0537c(int i) {
            super(i);
        }

        @Override // androidx.core.p032h.C0534h.C0536b, androidx.core.p032h.C0534h.AbstractC0535a
        /* renamed from: a */
        public T mo27369a() {
            T t;
            synchronized (this.f4903a) {
                t = (T) super.mo27369a();
            }
            return t;
        }

        @Override // androidx.core.p032h.C0534h.C0536b, androidx.core.p032h.C0534h.AbstractC0535a
        /* renamed from: a */
        public boolean mo27368a(@NonNull T t) {
            boolean a;
            synchronized (this.f4903a) {
                a = super.mo27368a(t);
            }
            return a;
        }
    }
}
