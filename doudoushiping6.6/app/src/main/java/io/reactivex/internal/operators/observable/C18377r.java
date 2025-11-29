package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.observers.C18560l;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.operators.observable.r */
/* loaded from: classes3.dex */
public final class C18377r<T, U> extends AbstractC18238a<T, T> {

    /* renamed from: b */
    final AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> f58461b;

    public C18377r(AbstractC17740ae<T> aeVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> hVar) {
        super(aeVar);
        this.f58461b = hVar;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    public void mo409a(AbstractC17742ag<? super T> agVar) {
        this.f58049a.subscribe(new C18378a(new C18560l(agVar), this.f58461b));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.r$a */
    /* loaded from: classes.dex */
    public static final class C18378a<T, U> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super T> f58462a;

        /* renamed from: b */
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> f58463b;

        /* renamed from: c */
        AbstractC17789b f58464c;

        /* renamed from: d */
        final AtomicReference<AbstractC17789b> f58465d = new AtomicReference<>();

        /* renamed from: e */
        volatile long f58466e;

        /* renamed from: f */
        boolean f58467f;

        C18378a(AbstractC17742ag<? super T> agVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> hVar) {
            this.f58462a = agVar;
            this.f58463b = hVar;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f58464c, bVar)) {
                this.f58464c = bVar;
                this.f58462a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            if (!this.f58467f) {
                long j = this.f58466e + 1;
                this.f58466e = j;
                AbstractC17789b bVar = this.f58465d.get();
                if (bVar != null) {
                    bVar.dispose();
                }
                try {
                    AbstractC17740ae aeVar = (AbstractC17740ae) C17871a.m16931a(this.f58463b.apply(t), "The ObservableSource supplied is null");
                    C18379a aVar = new C18379a(this, j, t);
                    if (this.f58465d.compareAndSet(bVar, aVar)) {
                        aeVar.subscribe(aVar);
                    }
                } catch (Throwable th) {
                    C17797a.m17024b(th);
                    dispose();
                    this.f58462a.onError(th);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            DisposableHelper.dispose(this.f58465d);
            this.f58462a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            if (!this.f58467f) {
                this.f58467f = true;
                AbstractC17789b bVar = this.f58465d.get();
                if (bVar != DisposableHelper.DISPOSED) {
                    ((C18379a) bVar).m16680a();
                    DisposableHelper.dispose(this.f58465d);
                    this.f58462a.onComplete();
                }
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f58464c.dispose();
            DisposableHelper.dispose(this.f58465d);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f58464c.isDisposed();
        }

        /* renamed from: a */
        void m16681a(long j, T t) {
            if (j == this.f58466e) {
                this.f58462a.onNext(t);
            }
        }

        /* renamed from: io.reactivex.internal.operators.observable.r$a$a */
        /* loaded from: classes.dex */
        static final class C18379a<T, U> extends AbstractC18552d<U> {

            /* renamed from: a */
            final C18378a<T, U> f58468a;

            /* renamed from: b */
            final long f58469b;

            /* renamed from: c */
            final T f58470c;

            /* renamed from: d */
            boolean f58471d;

            /* renamed from: e */
            final AtomicBoolean f58472e = new AtomicBoolean();

            C18379a(C18378a<T, U> aVar, long j, T t) {
                this.f58468a = aVar;
                this.f58469b = j;
                this.f58470c = t;
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onNext(U u) {
                if (!this.f58471d) {
                    this.f58471d = true;
                    dispose();
                    m16680a();
                }
            }

            /* renamed from: a */
            void m16680a() {
                if (this.f58472e.compareAndSet(false, true)) {
                    this.f58468a.m16681a(this.f58469b, this.f58470c);
                }
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                if (this.f58471d) {
                    C17793a.m17090a(th);
                    return;
                }
                this.f58471d = true;
                this.f58468a.onError(th);
            }

            @Override // io.reactivex.AbstractC17742ag
            public void onComplete() {
                if (!this.f58471d) {
                    this.f58471d = true;
                    m16680a();
                }
            }
        }
    }
}
