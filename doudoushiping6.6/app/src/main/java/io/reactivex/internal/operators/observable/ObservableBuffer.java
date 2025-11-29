package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.disposables.AbstractC17789b;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends AbstractC18238a<T, U> {

    /* renamed from: b */
    final int f57741b;

    /* renamed from: c */
    final int f57742c;

    /* renamed from: d */
    final Callable<U> f57743d;

    public ObservableBuffer(AbstractC17740ae<T> aeVar, int i, int i2, Callable<U> callable) {
        super(aeVar);
        this.f57741b = i;
        this.f57742c = i2;
        this.f57743d = callable;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super U> agVar) {
        int i = this.f57742c;
        int i2 = this.f57741b;
        if (i == i2) {
            C18191a aVar = new C18191a(agVar, i2, this.f57743d);
            if (aVar.m16782a()) {
                this.f58049a.subscribe(aVar);
                return;
            }
            return;
        }
        this.f58049a.subscribe(new BufferSkipObserver(agVar, this.f57741b, this.f57742c, this.f57743d));
    }

    /* renamed from: io.reactivex.internal.operators.observable.ObservableBuffer$a */
    /* loaded from: classes.dex */
    static final class C18191a<T, U extends Collection<? super T>> implements AbstractC17742ag<T>, AbstractC17789b {

        /* renamed from: a */
        final AbstractC17742ag<? super U> f57745a;

        /* renamed from: b */
        final int f57746b;

        /* renamed from: c */
        final Callable<U> f57747c;

        /* renamed from: d */
        U f57748d;

        /* renamed from: e */
        int f57749e;

        /* renamed from: f */
        AbstractC17789b f57750f;

        C18191a(AbstractC17742ag<? super U> agVar, int i, Callable<U> callable) {
            this.f57745a = agVar;
            this.f57746b = i;
            this.f57747c = callable;
        }

        /* renamed from: a */
        boolean m16782a() {
            try {
                this.f57748d = (U) C17871a.m16931a(this.f57747c.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.f57748d = null;
                AbstractC17789b bVar = this.f57750f;
                if (bVar == null) {
                    EmptyDisposable.error(th, this.f57745a);
                    return false;
                }
                bVar.dispose();
                this.f57745a.onError(th);
                return false;
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57750f, bVar)) {
                this.f57750f = bVar;
                this.f57745a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57750f.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57750f.isDisposed();
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            U u = this.f57748d;
            if (u != null) {
                u.add(t);
                int i = this.f57749e + 1;
                this.f57749e = i;
                if (i >= this.f57746b) {
                    this.f57745a.onNext(u);
                    this.f57749e = 0;
                    m16782a();
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.f57748d = null;
            this.f57745a.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            U u = this.f57748d;
            if (u != null) {
                this.f57748d = null;
                if (!u.isEmpty()) {
                    this.f57745a.onNext(u);
                }
                this.f57745a.onComplete();
            }
        }
    }

    /* loaded from: classes.dex */
    static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements AbstractC17742ag<T>, AbstractC17789b {
        private static final long serialVersionUID = -8223395059921494546L;
        final AbstractC17742ag<? super U> actual;
        final Callable<U> bufferSupplier;
        final ArrayDeque<U> buffers = new ArrayDeque<>();
        final int count;
        long index;

        /* renamed from: s */
        AbstractC17789b f57744s;
        final int skip;

        BufferSkipObserver(AbstractC17742ag<? super U> agVar, int i, int i2, Callable<U> callable) {
            this.actual = agVar;
            this.count = i;
            this.skip = i2;
            this.bufferSupplier = callable;
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onSubscribe(AbstractC17789b bVar) {
            if (DisposableHelper.validate(this.f57744s, bVar)) {
                this.f57744s = bVar;
                this.actual.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            this.f57744s.dispose();
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return this.f57744s.isDisposed();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.AbstractC17742ag
        public void onNext(T t) {
            long j = this.index;
            this.index = 1 + j;
            if (j % this.skip == 0) {
                try {
                    this.buffers.offer((Collection) C17871a.m16931a(this.bufferSupplier.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources."));
                } catch (Throwable th) {
                    this.buffers.clear();
                    this.f57744s.dispose();
                    this.actual.onError(th);
                    return;
                }
            }
            Iterator<U> it2 = this.buffers.iterator();
            while (it2.hasNext()) {
                U next = it2.next();
                next.add(t);
                if (this.count <= next.size()) {
                    it2.remove();
                    this.actual.onNext(next);
                }
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            this.buffers.clear();
            this.actual.onError(th);
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
            while (!this.buffers.isEmpty()) {
                this.actual.onNext(this.buffers.poll());
            }
            this.actual.onComplete();
        }
    }
}
