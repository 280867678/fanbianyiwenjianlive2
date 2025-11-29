package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes.dex */
public final class AsyncDifferConfig<T> {
    @NonNull

    /* renamed from: a */
    private final Executor f6420a;
    @NonNull

    /* renamed from: b */
    private final Executor f6421b;
    @NonNull

    /* renamed from: c */
    private final DiffUtil.AbstractC0875c<T> f6422c;

    AsyncDifferConfig(@NonNull Executor executor, @NonNull Executor executor2, @NonNull DiffUtil.AbstractC0875c<T> cVar) {
        this.f6420a = executor;
        this.f6421b = executor2;
        this.f6422c = cVar;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public Executor m32273a() {
        return this.f6420a;
    }

    @NonNull
    /* renamed from: b */
    public Executor m32272b() {
        return this.f6421b;
    }

    @NonNull
    /* renamed from: c */
    public DiffUtil.AbstractC0875c<T> m32271c() {
        return this.f6422c;
    }

    /* compiled from: AsyncDifferConfig.java */
    /* renamed from: androidx.recyclerview.widget.c$a */
    /* loaded from: classes.dex */
    public static final class C0851a<T> {

        /* renamed from: d */
        private static final Object f6423d = new Object();

        /* renamed from: e */
        private static Executor f6424e = null;

        /* renamed from: a */
        private Executor f6425a;

        /* renamed from: b */
        private Executor f6426b;

        /* renamed from: c */
        private final DiffUtil.AbstractC0875c<T> f6427c;

        public C0851a(@NonNull DiffUtil.AbstractC0875c<T> cVar) {
            this.f6427c = cVar;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        /* renamed from: a */
        public C0851a<T> m32269a(Executor executor) {
            this.f6425a = executor;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0851a<T> m32268b(Executor executor) {
            this.f6426b = executor;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public AsyncDifferConfig<T> m32270a() {
            if (this.f6426b == null) {
                synchronized (f6423d) {
                    if (f6424e == null) {
                        f6424e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f6426b = f6424e;
            }
            return new AsyncDifferConfig<>(this.f6425a, this.f6426b, this.f6427c);
        }
    }
}
