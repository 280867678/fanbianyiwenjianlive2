package androidx.core.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class Pools {

    /* loaded from: classes.dex */
    public interface Pool<T> {
        @Nullable
        /* renamed from: a */
        T mo32039a();

        /* renamed from: a */
        boolean mo32038a(@NonNull T t);
    }

    /* loaded from: classes.dex */
    public static class SynchronizedPool<T> extends SimplePool<T> {

        /* renamed from: c */
        public final Object f3530c = new Object();

        public SynchronizedPool(int i) {
            super(i);
        }

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        /* renamed from: a */
        public T mo32039a() {
            T t;
            synchronized (this.f3530c) {
                t = (T) super.mo32039a();
            }
            return t;
        }

        @Override // androidx.core.util.Pools.SimplePool, androidx.core.util.Pools.Pool
        /* renamed from: a */
        public boolean mo32038a(@NonNull T t) {
            boolean a;
            synchronized (this.f3530c) {
                a = super.mo32038a(t);
            }
            return a;
        }
    }

    /* loaded from: classes.dex */
    public static class SimplePool<T> implements Pool<T> {

        /* renamed from: a */
        public final Object[] f3528a;

        /* renamed from: b */
        public int f3529b;

        public SimplePool(int i) {
            if (i > 0) {
                this.f3528a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        @Override // androidx.core.util.Pools.Pool
        /* renamed from: a */
        public T mo32039a() {
            int i = this.f3529b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f3528a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f3529b = i - 1;
            return t;
        }

        /* renamed from: b */
        public final boolean m39788b(@NonNull T t) {
            for (int i = 0; i < this.f3529b; i++) {
                if (this.f3528a[i] == t) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.core.util.Pools.Pool
        /* renamed from: a */
        public boolean mo32038a(@NonNull T t) {
            if (!m39788b(t)) {
                int i = this.f3529b;
                Object[] objArr = this.f3528a;
                if (i >= objArr.length) {
                    return false;
                }
                objArr[i] = t;
                this.f3529b = i + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }
}
