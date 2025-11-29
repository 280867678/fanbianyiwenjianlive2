package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.C18589y;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.AbstractC18552d;
import io.reactivex.p470e.C17793a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.reactivex.internal.operators.observable.b */
/* loaded from: classes3.dex */
public final class C18283b<T> implements Iterable<T> {

    /* renamed from: a */
    final AbstractC17740ae<T> f58159a;

    public C18283b(AbstractC17740ae<T> aeVar) {
        this.f58159a = aeVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        C18284a aVar = new C18284a();
        AbstractC18590z.m15136i((AbstractC17740ae) this.f58159a).m15529A().subscribe(aVar);
        return aVar;
    }

    /* renamed from: io.reactivex.internal.operators.observable.b$a */
    /* loaded from: classes.dex */
    static final class C18284a<T> extends AbstractC18552d<C18589y<T>> implements Iterator<T> {

        /* renamed from: a */
        C18589y<T> f58160a;

        /* renamed from: b */
        final Semaphore f58161b = new Semaphore(0);

        /* renamed from: c */
        final AtomicReference<C18589y<T>> f58162c = new AtomicReference<>();

        @Override // io.reactivex.AbstractC17742ag
        public void onComplete() {
        }

        C18284a() {
        }

        /* renamed from: a */
        public void onNext(C18589y<T> yVar) {
            if (this.f58162c.getAndSet(yVar) == null) {
                this.f58161b.release();
            }
        }

        @Override // io.reactivex.AbstractC17742ag
        public void onError(Throwable th) {
            C17793a.m17090a(th);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            C18589y<T> yVar = this.f58160a;
            if (yVar == null || !yVar.m15534b()) {
                if (this.f58160a == null) {
                    try {
                        C18522c.m16572a();
                        this.f58161b.acquire();
                        C18589y<T> andSet = this.f58162c.getAndSet(null);
                        this.f58160a = andSet;
                        if (andSet.m15534b()) {
                            throw ExceptionHelper.m16589a(andSet.m15531e());
                        }
                    } catch (InterruptedException e) {
                        dispose();
                        this.f58160a = C18589y.m15535a((Throwable) e);
                        throw ExceptionHelper.m16589a(e);
                    }
                }
                return this.f58160a.m15533c();
            }
            throw ExceptionHelper.m16589a(this.f58160a.m15531e());
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T d = this.f58160a.m15532d();
                this.f58160a = null;
                return d;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }
}
