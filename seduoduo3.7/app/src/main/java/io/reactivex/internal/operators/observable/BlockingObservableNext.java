package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class BlockingObservableNext<T> implements Iterable<T> {

    /* renamed from: a */
    public final ObservableSource<T> f37927a;

    /* loaded from: classes2.dex */
    static final class NextIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public final NextObserver<T> f37928a;

        /* renamed from: b */
        public final ObservableSource<T> f37929b;

        /* renamed from: c */
        public T f37930c;

        /* renamed from: d */
        public boolean f37931d = true;

        /* renamed from: e */
        public boolean f37932e = true;

        /* renamed from: f */
        public Throwable f37933f;

        /* renamed from: g */
        public boolean f37934g;

        public NextIterator(ObservableSource<T> observableSource, NextObserver<T> nextObserver) {
            this.f37929b = observableSource;
            this.f37928a = nextObserver;
        }

        /* renamed from: a */
        public final boolean m5136a() {
            if (!this.f37934g) {
                this.f37934g = true;
                this.f37928a.m5134g();
                new ObservableMaterialize(this.f37929b).mo4970a(this.f37928a);
            }
            try {
                Notification<T> h = this.f37928a.m5133h();
                if (h.m5715f()) {
                    this.f37932e = false;
                    this.f37930c = h.m5718c();
                    return true;
                }
                this.f37931d = false;
                if (h.m5717d()) {
                    return false;
                }
                this.f37933f = h.m5719b();
                throw ExceptionHelper.m4673b(this.f37933f);
            } catch (InterruptedException e) {
                this.f37928a.mo124a();
                this.f37933f = e;
                throw ExceptionHelper.m4673b(e);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f37933f;
            if (th != null) {
                throw ExceptionHelper.m4673b(th);
            } else if (!this.f37931d) {
                return false;
            } else {
                return !this.f37932e || m5136a();
            }
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f37933f;
            if (th != null) {
                throw ExceptionHelper.m4673b(th);
            } else if (hasNext()) {
                this.f37932e = true;
                return this.f37930c;
            } else {
                throw new NoSuchElementException("No more elements");
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class NextObserver<T> extends DisposableObserver<Notification<T>> {

        /* renamed from: b */
        public final BlockingQueue<Notification<T>> f37935b = new ArrayBlockingQueue(1);

        /* renamed from: c */
        public final AtomicInteger f37936c = new AtomicInteger();

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo118a(Object obj) {
            m5135a((Notification) ((Notification) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
        }

        /* renamed from: g */
        public void m5134g() {
            this.f37936c.set(1);
        }

        /* renamed from: h */
        public Notification<T> m5133h() throws InterruptedException {
            m5134g();
            BlockingHelper.m4688a();
            return this.f37935b.take();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5135a(Notification<T> notification) {
            if (this.f37936c.getAndSet(0) == 1 || !notification.m5715f()) {
                while (!this.f37935b.offer(notification)) {
                    Notification<T> poll = this.f37935b.poll();
                    if (poll != null && !poll.m5715f()) {
                        notification = poll;
                    }
                }
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new NextIterator(this.f37927a, new NextObserver());
    }
}
