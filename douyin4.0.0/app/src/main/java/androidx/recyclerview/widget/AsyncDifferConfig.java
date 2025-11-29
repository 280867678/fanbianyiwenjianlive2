package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.DiffUtil;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes.dex */
public final class AsyncDifferConfig<T> {
    @Nullable

    /* renamed from: a */
    private final Executor f7702a;
    @NonNull

    /* renamed from: b */
    private final Executor f7703b;
    @NonNull

    /* renamed from: c */
    private final DiffUtil.AbstractC1018e<T> f7704c;

    AsyncDifferConfig(@Nullable Executor executor, @NonNull Executor executor2, @NonNull DiffUtil.AbstractC1018e<T> eVar) {
        this.f7702a = executor;
        this.f7703b = executor2;
        this.f7704c = eVar;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public Executor m36338a() {
        return this.f7702a;
    }

    @NonNull
    /* renamed from: b */
    public Executor m36337b() {
        return this.f7703b;
    }

    @NonNull
    /* renamed from: c */
    public DiffUtil.AbstractC1018e<T> m36336c() {
        return this.f7704c;
    }

    /* compiled from: AsyncDifferConfig.java */
    /* renamed from: androidx.recyclerview.widget.c$a */
    /* loaded from: classes.dex */
    public static final class C0991a<T> {

        /* renamed from: d */
        private static final Object f7705d = new Object();

        /* renamed from: e */
        private static Executor f7706e = null;
        @Nullable

        /* renamed from: a */
        private Executor f7707a;

        /* renamed from: b */
        private Executor f7708b;

        /* renamed from: c */
        private final DiffUtil.AbstractC1018e<T> f7709c;

        public C0991a(@NonNull DiffUtil.AbstractC1018e<T> eVar) {
            this.f7709c = eVar;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        /* renamed from: a */
        public C0991a<T> m36334a(Executor executor) {
            this.f7707a = executor;
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C0991a<T> m36333b(Executor executor) {
            this.f7708b = executor;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public AsyncDifferConfig<T> m36335a() {
            if (this.f7708b == null) {
                synchronized (f7705d) {
                    if (f7706e == null) {
                        f7706e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f7708b = f7706e;
            }
            return new AsyncDifferConfig<>(this.f7707a, this.f7708b, this.f7709c);
        }
    }
}
