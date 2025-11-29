package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class BlockingObservableLatest<T> implements Iterable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f37919a;

    /* loaded from: classes2.dex */
    static final class BlockingObservableLatestIterator<T> extends DisposableObserver<Notification<T>> implements Iterator<T> {

        /* renamed from: b */
        public Notification<T> f37920b;

        /* renamed from: c */
        public final Semaphore f37921c = new Semaphore(0);

        /* renamed from: d */
        public final AtomicReference<Notification<T>> f37922d = new AtomicReference<>();

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo118a(Object obj) {
            m5138a((Notification) ((Notification) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Notification<T> notification = this.f37920b;
            if (notification == null || !notification.m5716e()) {
                if (this.f37920b == null) {
                    try {
                        BlockingHelper.m4688a();
                        this.f37921c.acquire();
                        Notification<T> andSet = this.f37922d.getAndSet(null);
                        this.f37920b = andSet;
                        if (andSet.m5716e()) {
                            throw ExceptionHelper.m4673b(andSet.m5719b());
                        }
                    } catch (InterruptedException e) {
                        mo124a();
                        this.f37920b = Notification.m5720a((Throwable) e);
                        throw ExceptionHelper.m4673b(e);
                    }
                }
                return this.f37920b.m5715f();
            }
            throw ExceptionHelper.m4673b(this.f37920b.m5719b());
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                T c = this.f37920b.m5718c();
                this.f37920b = null;
                return c;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }

        /* renamed from: a */
        public void m5138a(Notification<T> notification) {
            if (this.f37922d.getAndSet(notification) == null) {
                this.f37921c.release();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            RxJavaPlugins.m4582b(th);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        BlockingObservableLatestIterator blockingObservableLatestIterator = new BlockingObservableLatestIterator();
        Observable.m5689b((ObservableSource) this.f37919a).m5679f().mo4970a(blockingObservableLatestIterator);
        return blockingObservableLatestIterator;
    }
}
