package io.reactivex.internal.schedulers;

import io.reactivex.AbstractC17743ah;
import io.reactivex.annotations.AbstractC17758e;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.disposables.C17788a;
import io.reactivex.internal.disposables.C17833b;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.schedulers.AbstractC18494i;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.schedulers.a */
/* loaded from: classes3.dex */
public final class C18479a extends AbstractC17743ah implements AbstractC18494i {

    /* renamed from: g */
    final ThreadFactory f58828g;

    /* renamed from: h */
    final AtomicReference<C18481b> f58829h;

    /* renamed from: d */
    static final String f58823d = "rx2.computation-threads";

    /* renamed from: e */
    static final int f58824e = m16641a(Runtime.getRuntime().availableProcessors(), Integer.getInteger(f58823d, 0).intValue());

    /* renamed from: f */
    static final C18482c f58825f = new C18482c(new RxThreadFactory("RxComputationShutdown"));

    /* renamed from: i */
    private static final String f58826i = "RxComputationThreadPool";

    /* renamed from: j */
    private static final String f58827j = "rx2.computation-priority";

    /* renamed from: c */
    static final RxThreadFactory f58822c = new RxThreadFactory(f58826i, Math.max(1, Math.min(10, Integer.getInteger(f58827j, 5).intValue())), true);

    /* renamed from: b */
    static final C18481b f58821b = new C18481b(0, f58822c);

    /* renamed from: a */
    static int m16641a(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    static {
        f58825f.dispose();
        f58821b.m16639b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.schedulers.a$b */
    /* loaded from: classes3.dex */
    public static final class C18481b implements AbstractC18494i {

        /* renamed from: a */
        final int f58835a;

        /* renamed from: b */
        final C18482c[] f58836b;

        /* renamed from: c */
        long f58837c;

        C18481b(int i, ThreadFactory threadFactory) {
            this.f58835a = i;
            this.f58836b = new C18482c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f58836b[i2] = new C18482c(threadFactory);
            }
        }

        /* renamed from: a */
        public C18482c m16640a() {
            int i = this.f58835a;
            if (i == 0) {
                return C18479a.f58825f;
            }
            C18482c[] cVarArr = this.f58836b;
            long j = this.f58837c;
            this.f58837c = 1 + j;
            return cVarArr[(int) (j % i)];
        }

        /* renamed from: b */
        public void m16639b() {
            for (C18482c cVar : this.f58836b) {
                cVar.dispose();
            }
        }

        @Override // io.reactivex.internal.schedulers.AbstractC18494i
        /* renamed from: a */
        public void mo16622a(int i, AbstractC18494i.AbstractC18495a aVar) {
            int i2 = this.f58835a;
            if (i2 == 0) {
                for (int i3 = 0; i3 < i; i3++) {
                    aVar.mo16621a(i3, C18479a.f58825f);
                }
                return;
            }
            int i4 = ((int) this.f58837c) % i2;
            for (int i5 = 0; i5 < i; i5++) {
                aVar.mo16621a(i5, new C18480a(this.f58836b[i4]));
                i4++;
                if (i4 == i2) {
                    i4 = 0;
                }
            }
            this.f58837c = i4;
        }
    }

    public C18479a() {
        this(f58822c);
    }

    public C18479a(ThreadFactory threadFactory) {
        this.f58828g = threadFactory;
        this.f58829h = new AtomicReference<>(f58821b);
        mo16612c();
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: b */
    public AbstractC17743ah.AbstractC17746c mo16608b() {
        return new C18480a(this.f58829h.get().m16640a());
    }

    @Override // io.reactivex.internal.schedulers.AbstractC18494i
    /* renamed from: a */
    public void mo16622a(int i, AbstractC18494i.AbstractC18495a aVar) {
        C17871a.m16936a(i, "number > 0 required");
        this.f58829h.get().mo16622a(i, aVar);
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16609a(@AbstractC17758e Runnable runnable, long j, TimeUnit timeUnit) {
        return this.f58829h.get().m16640a().m16623b(runnable, j, timeUnit);
    }

    @Override // io.reactivex.AbstractC17743ah
    @AbstractC17758e
    /* renamed from: a */
    public AbstractC17789b mo16614a(@AbstractC17758e Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.f58829h.get().m16640a().m16624b(runnable, j, j2, timeUnit);
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: c */
    public void mo16612c() {
        C18481b bVar = new C18481b(f58824e, this.f58828g);
        if (!this.f58829h.compareAndSet(f58821b, bVar)) {
            bVar.m16639b();
        }
    }

    @Override // io.reactivex.AbstractC17743ah
    /* renamed from: d */
    public void mo16611d() {
        C18481b bVar;
        C18481b bVar2;
        do {
            bVar = this.f58829h.get();
            bVar2 = f58821b;
            if (bVar == bVar2) {
                return;
            }
        } while (!this.f58829h.compareAndSet(bVar, bVar2));
        bVar.m16639b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.schedulers.a$a */
    /* loaded from: classes3.dex */
    public static final class C18480a extends AbstractC17743ah.AbstractC17746c {

        /* renamed from: a */
        volatile boolean f58830a;

        /* renamed from: b */
        private final C17833b f58831b = new C17833b();

        /* renamed from: c */
        private final C17788a f58832c = new C17788a();

        /* renamed from: d */
        private final C17833b f58833d = new C17833b();

        /* renamed from: e */
        private final C18482c f58834e;

        C18480a(C18482c cVar) {
            this.f58834e = cVar;
            this.f58833d.mo16997a(this.f58831b);
            this.f58833d.mo16997a(this.f58832c);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            if (!this.f58830a) {
                this.f58830a = true;
                this.f58833d.dispose();
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58830a;
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16605a(@AbstractC17758e Runnable runnable) {
            if (this.f58830a) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f58834e.m16626a(runnable, 0L, TimeUnit.MILLISECONDS, this.f58831b);
        }

        @Override // io.reactivex.AbstractC17743ah.AbstractC17746c
        @AbstractC17758e
        /* renamed from: a */
        public AbstractC17789b mo16603a(@AbstractC17758e Runnable runnable, long j, @AbstractC17758e TimeUnit timeUnit) {
            if (this.f58830a) {
                return EmptyDisposable.INSTANCE;
            }
            return this.f58834e.m16626a(runnable, j, timeUnit, this.f58832c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.schedulers.a$c */
    /* loaded from: classes3.dex */
    public static final class C18482c extends C18492g {
        C18482c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }
}
