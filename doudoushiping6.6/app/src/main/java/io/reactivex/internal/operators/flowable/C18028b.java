package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.C18589y;
import io.reactivex.internal.util.C18522c;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.p470e.C17793a;
import io.reactivex.subscribers.AbstractC18580b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.p551b.AbstractC20359b;

/* renamed from: io.reactivex.internal.operators.flowable.b */
/* loaded from: classes3.dex */
public final class C18028b<T> implements Iterable<T> {

    /* renamed from: a */
    final AbstractC20359b<? extends T> f57174a;

    public C18028b(AbstractC20359b<? extends T> bVar) {
        this.f57174a = bVar;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        C18029a aVar = new C18029a();
        AbstractC18536j.m16177d((AbstractC20359b) this.f57174a).m16027x().m16385a((AbstractC18541o<? super C18589y<T>>) aVar);
        return aVar;
    }

    /* renamed from: io.reactivex.internal.operators.flowable.b$a */
    /* loaded from: classes.dex */
    static final class C18029a<T> extends AbstractC18580b<C18589y<T>> implements Iterator<T> {

        /* renamed from: a */
        final Semaphore f57175a = new Semaphore(0);

        /* renamed from: b */
        final AtomicReference<C18589y<T>> f57176b = new AtomicReference<>();

        /* renamed from: c */
        C18589y<T> f57177c;

        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
        }

        C18029a() {
        }

        /* renamed from: a */
        public void onNext(C18589y<T> yVar) {
            if (this.f57176b.getAndSet(yVar) == null) {
                this.f57175a.release();
            }
        }

        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            C17793a.m17090a(th);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            C18589y<T> yVar = this.f57177c;
            if (yVar == null || !yVar.m15534b()) {
                C18589y<T> yVar2 = this.f57177c;
                if ((yVar2 == null || yVar2.m15533c()) && this.f57177c == null) {
                    try {
                        C18522c.m16572a();
                        this.f57175a.acquire();
                        C18589y<T> andSet = this.f57176b.getAndSet(null);
                        this.f57177c = andSet;
                        if (andSet.m15534b()) {
                            throw ExceptionHelper.m16589a(andSet.m15531e());
                        }
                    } catch (InterruptedException e) {
                        dispose();
                        this.f57177c = C18589y.m15535a((Throwable) e);
                        throw ExceptionHelper.m16589a(e);
                    }
                }
                return this.f57177c.m15533c();
            }
            throw ExceptionHelper.m16589a(this.f57177c.m15531e());
        }

        @Override // java.util.Iterator
        public T next() {
            if (!hasNext() || !this.f57177c.m15533c()) {
                throw new NoSuchElementException();
            }
            T d = this.f57177c.m15532d();
            this.f57177c = null;
            return d;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }
}
