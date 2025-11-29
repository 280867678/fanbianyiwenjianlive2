package androidx.recyclerview.widget;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.recyclerview.widget.i;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: AsyncDifferConfig.java */
/* loaded from: classes.dex */
public final class c<T> {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Executor f1623a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f1624b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final i.f<T> f1625c;

    /* compiled from: AsyncDifferConfig.java */
    /* loaded from: classes.dex */
    public static final class a<T> {

        /* renamed from: d  reason: collision with root package name */
        private static final Object f1626d = new Object();
        private static Executor e;
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private Executor f1627a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f1628b;

        /* renamed from: c  reason: collision with root package name */
        private final i.f<T> f1629c;

        public a(@NonNull i.f<T> fVar) {
            this.f1629c = fVar;
        }

        @NonNull
        public a<T> a(Executor executor) {
            this.f1628b = executor;
            return this;
        }

        @NonNull
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public a<T> b(Executor executor) {
            this.f1627a = executor;
            return this;
        }

        @NonNull
        public c<T> a() {
            if (this.f1628b == null) {
                synchronized (f1626d) {
                    if (e == null) {
                        e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f1628b = e;
            }
            return new c<>(this.f1627a, this.f1628b, this.f1629c);
        }
    }

    c(@Nullable Executor executor, @NonNull Executor executor2, @NonNull i.f<T> fVar) {
        this.f1623a = executor;
        this.f1624b = executor2;
        this.f1625c = fVar;
    }

    @NonNull
    public Executor a() {
        return this.f1624b;
    }

    @NonNull
    public i.f<T> b() {
        return this.f1625c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Executor c() {
        return this.f1623a;
    }
}
