package androidx.core.i;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: Pools.java */
/* loaded from: classes.dex */
public final class h {

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    public interface a<T> {
        @Nullable
        T a();

        boolean a(@NonNull T t);
    }

    private h() {
    }

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    public static class c<T> extends b<T> {

        /* renamed from: c  reason: collision with root package name */
        private final Object f980c = new Object();

        public c(int i) {
            super(i);
        }

        @Override // androidx.core.i.h.b, androidx.core.i.h.a
        public T a() {
            T t;
            synchronized (this.f980c) {
                t = (T) super.a();
            }
            return t;
        }

        @Override // androidx.core.i.h.b, androidx.core.i.h.a
        public boolean a(@NonNull T t) {
            boolean a2;
            synchronized (this.f980c) {
                a2 = super.a(t);
            }
            return a2;
        }
    }

    /* compiled from: Pools.java */
    /* loaded from: classes.dex */
    public static class b<T> implements a<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Object[] f978a;

        /* renamed from: b  reason: collision with root package name */
        private int f979b;

        public b(int i) {
            if (i > 0) {
                this.f978a = new Object[i];
                return;
            }
            throw new IllegalArgumentException("The max pool size must be > 0");
        }

        private boolean b(@NonNull T t) {
            for (int i = 0; i < this.f979b; i++) {
                if (this.f978a[i] == t) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.core.i.h.a
        public T a() {
            int i = this.f979b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f978a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f979b = i - 1;
            return t;
        }

        @Override // androidx.core.i.h.a
        public boolean a(@NonNull T t) {
            if (!b(t)) {
                int i = this.f979b;
                Object[] objArr = this.f978a;
                if (i >= objArr.length) {
                    return false;
                }
                objArr[i] = t;
                this.f979b = i + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }
}
