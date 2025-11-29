package p392d.p393a.p400r.p405e.p408c;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p392d.p393a.AbstractC6912h;
import p392d.p393a.AbstractC6914j;
import p392d.p393a.p397o.AbstractC6928b;
import p392d.p393a.p400r.p401a.EnumC6949b;
import p392d.p393a.p400r.p411h.C7050b;
import p392d.p393a.p400r.p411h.C7053d;

/* renamed from: d.a.r.e.c.t */
/* loaded from: classes2.dex */
public final class C7019t<T, U> extends AbstractC6983a<T, T> {

    /* renamed from: b */
    final AbstractC6912h<? extends U> f28913b;

    /* renamed from: d.a.r.e.c.t$a */
    /* loaded from: classes2.dex */
    static final class C7020a<T, U> extends AtomicInteger implements AbstractC6914j<T>, AbstractC6928b {

        /* renamed from: a */
        final AbstractC6914j<? super T> f28914a;

        /* renamed from: b */
        final AtomicReference<AbstractC6928b> f28915b = new AtomicReference<>();

        /* renamed from: c */
        final C7020a<T, U>.C7021a f28916c = new C7021a();

        /* renamed from: d */
        final C7050b f28917d = new C7050b();

        /* renamed from: d.a.r.e.c.t$a$a */
        /* loaded from: classes2.dex */
        final class C7021a extends AtomicReference<AbstractC6928b> implements AbstractC6914j<U> {
            C7021a() {
            }

            @Override // p392d.p393a.AbstractC6914j
            /* renamed from: a */
            public void mo216a(Throwable th) {
                C7020a.this.m2360e(th);
            }

            @Override // p392d.p393a.AbstractC6914j
            /* renamed from: b */
            public void mo215b(AbstractC6928b abstractC6928b) {
                EnumC6949b.setOnce(this, abstractC6928b);
            }

            @Override // p392d.p393a.AbstractC6914j
            /* renamed from: c */
            public void mo214c(U u) {
                EnumC6949b.dispose(this);
                C7020a.this.m2361d();
            }

            @Override // p392d.p393a.AbstractC6914j
            public void onComplete() {
                C7020a.this.m2361d();
            }
        }

        C7020a(AbstractC6914j<? super T> abstractC6914j) {
            this.f28914a = abstractC6914j;
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: a */
        public void mo216a(Throwable th) {
            EnumC6949b.dispose(this.f28916c);
            C7053d.m2301b(this.f28914a, th, this, this.f28917d);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: b */
        public void mo215b(AbstractC6928b abstractC6928b) {
            EnumC6949b.setOnce(this.f28915b, abstractC6928b);
        }

        @Override // p392d.p393a.AbstractC6914j
        /* renamed from: c */
        public void mo214c(T t) {
            C7053d.m2300c(this.f28914a, t, this, this.f28917d);
        }

        /* renamed from: d */
        void m2361d() {
            EnumC6949b.dispose(this.f28915b);
            C7053d.m2302a(this.f28914a, this, this.f28917d);
        }

        @Override // p392d.p393a.p397o.AbstractC6928b
        public void dispose() {
            EnumC6949b.dispose(this.f28915b);
            EnumC6949b.dispose(this.f28916c);
        }

        /* renamed from: e */
        void m2360e(Throwable th) {
            EnumC6949b.dispose(this.f28915b);
            C7053d.m2301b(this.f28914a, th, this, this.f28917d);
        }

        @Override // p392d.p393a.AbstractC6914j
        public void onComplete() {
            EnumC6949b.dispose(this.f28916c);
            C7053d.m2302a(this.f28914a, this, this.f28917d);
        }
    }

    public C7019t(AbstractC6912h<T> abstractC6912h, AbstractC6912h<? extends U> abstractC6912h2) {
        super(abstractC6912h);
        this.f28913b = abstractC6912h2;
    }

    @Override // p392d.p393a.AbstractC6910g
    /* renamed from: z */
    public void mo217z(AbstractC6914j<? super T> abstractC6914j) {
        C7020a c7020a = new C7020a(abstractC6914j);
        abstractC6914j.mo215b(c7020a);
        this.f28913b.mo2376d(c7020a.f28916c);
        this.f28815a.mo2376d(c7020a);
    }
}
