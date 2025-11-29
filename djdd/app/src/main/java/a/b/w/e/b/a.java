package a.b.w.e.b;

import a.b.a.g0;
import a.b.a.o0;
import a.b.w.g.d;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: AsyncDifferConfig.java */
/* loaded from: classes.dex */
public final class a<T> {
    @g0

    /* renamed from: a  reason: collision with root package name */
    private final Executor f720a;
    @g0

    /* renamed from: b  reason: collision with root package name */
    private final Executor f721b;
    @g0

    /* renamed from: c  reason: collision with root package name */
    private final d.AbstractC0046d<T> f722c;

    /* compiled from: AsyncDifferConfig.java */
    /* renamed from: a.b.w.e.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0041a<T> {

        /* renamed from: d  reason: collision with root package name */
        private static final Object f723d = new Object();

        /* renamed from: e  reason: collision with root package name */
        private static Executor f724e;

        /* renamed from: a  reason: collision with root package name */
        private Executor f725a;

        /* renamed from: b  reason: collision with root package name */
        private Executor f726b;

        /* renamed from: c  reason: collision with root package name */
        private final d.AbstractC0046d<T> f727c;

        public C0041a(@g0 d.AbstractC0046d<T> dVar) {
            this.f727c = dVar;
        }

        @g0
        public C0041a<T> a(Executor executor) {
            this.f726b = executor;
            return this;
        }

        @g0
        @o0({o0.a.LIBRARY_GROUP})
        public C0041a<T> b(Executor executor) {
            this.f725a = executor;
            return this;
        }

        @g0
        public a<T> a() {
            if (this.f726b == null) {
                synchronized (f723d) {
                    if (f724e == null) {
                        f724e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f726b = f724e;
            }
            return new a<>(this.f725a, this.f726b, this.f727c);
        }
    }

    a(@g0 Executor executor, @g0 Executor executor2, @g0 d.AbstractC0046d<T> dVar) {
        this.f720a = executor;
        this.f721b = executor2;
        this.f722c = dVar;
    }

    @g0
    public Executor a() {
        return this.f721b;
    }

    @g0
    public d.AbstractC0046d<T> b() {
        return this.f722c;
    }

    @g0
    @o0({o0.a.LIBRARY_GROUP})
    public Executor c() {
        return this.f720a;
    }
}
