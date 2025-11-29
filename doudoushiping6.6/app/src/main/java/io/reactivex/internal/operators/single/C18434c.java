package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;

/* renamed from: io.reactivex.internal.operators.single.c */
/* loaded from: classes.dex */
public final class C18434c<T> extends AbstractC17748ai<T> {

    /* renamed from: a */
    final AbstractC17761ao<? extends T> f58706a;

    /* renamed from: b */
    final long f58707b;

    /* renamed from: c */
    final TimeUnit f58708c;

    /* renamed from: d */
    final AbstractC17743ah f58709d;

    /* renamed from: e */
    final boolean f58710e;

    public C18434c(AbstractC17761ao<? extends T> aoVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar, boolean z) {
        this.f58706a = aoVar;
        this.f58707b = j;
        this.f58708c = timeUnit;
        this.f58709d = ahVar;
        this.f58710e = z;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super T> alVar) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        alVar.onSubscribe(sequentialDisposable);
        this.f58706a.mo17163a(new C18435a(sequentialDisposable, alVar));
    }

    /* renamed from: io.reactivex.internal.operators.single.c$a */
    /* loaded from: classes.dex */
    final class C18435a implements AbstractC17751al<T> {

        /* renamed from: a */
        final AbstractC17751al<? super T> f58711a;

        /* renamed from: c */
        private final SequentialDisposable f58713c;

        C18435a(SequentialDisposable sequentialDisposable, AbstractC17751al<? super T> alVar) {
            this.f58713c = sequentialDisposable;
            this.f58711a = alVar;
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSubscribe(AbstractC17789b bVar) {
            this.f58713c.replace(bVar);
        }

        @Override // io.reactivex.AbstractC17751al
        public void onSuccess(T t) {
            this.f58713c.replace(C18434c.this.f58709d.mo16609a(new RunnableC18437b(t), C18434c.this.f58707b, C18434c.this.f58708c));
        }

        @Override // io.reactivex.AbstractC17751al
        public void onError(Throwable th) {
            this.f58713c.replace(C18434c.this.f58709d.mo16609a(new RunnableC18436a(th), C18434c.this.f58710e ? C18434c.this.f58707b : 0L, C18434c.this.f58708c));
        }

        /* renamed from: io.reactivex.internal.operators.single.c$a$b */
        /* loaded from: classes.dex */
        final class RunnableC18437b implements Runnable {

            /* renamed from: b */
            private final T f58717b;

            RunnableC18437b(T t) {
                this.f58717b = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                C18435a.this.f58711a.onSuccess((T) this.f58717b);
            }
        }

        /* renamed from: io.reactivex.internal.operators.single.c$a$a */
        /* loaded from: classes.dex */
        final class RunnableC18436a implements Runnable {

            /* renamed from: b */
            private final Throwable f58715b;

            RunnableC18436a(Throwable th) {
                this.f58715b = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                C18435a.this.f58711a.onError(this.f58715b);
            }
        }
    }
}
