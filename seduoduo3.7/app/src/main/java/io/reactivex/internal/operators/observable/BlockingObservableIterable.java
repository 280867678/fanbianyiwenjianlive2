package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes2.dex */
public final class BlockingObservableIterable<T> implements Iterable<T> {

    /* renamed from: a */
    public final ObservableSource<? extends T> f37912a;

    /* renamed from: b */
    public final int f37913b;

    /* loaded from: classes2.dex */
    static final class BlockingObservableIterator<T> extends AtomicReference<Disposable> implements Observer<T>, Iterator<T>, Disposable {

        /* renamed from: a */
        public final SpscLinkedArrayQueue<T> f37914a;

        /* renamed from: b */
        public final Lock f37915b = new ReentrantLock();

        /* renamed from: c */
        public final Condition f37916c = this.f37915b.newCondition();

        /* renamed from: d */
        public volatile boolean f37917d;

        /* renamed from: e */
        public Throwable f37918e;

        public BlockingObservableIterator(int i) {
            this.f37914a = new SpscLinkedArrayQueue<>(i);
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            DisposableHelper.m5613c(this, disposable);
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f37917d = true;
            m5139f();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        /* renamed from: f */
        public void m5139f() {
            this.f37915b.lock();
            try {
                this.f37916c.signalAll();
            } finally {
                this.f37915b.unlock();
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            while (true) {
                boolean z = this.f37917d;
                boolean isEmpty = this.f37914a.isEmpty();
                if (z) {
                    Throwable th = this.f37918e;
                    if (th != null) {
                        throw ExceptionHelper.m4673b(th);
                    } else if (isEmpty) {
                        return false;
                    }
                }
                if (!isEmpty) {
                    return true;
                }
                try {
                    BlockingHelper.m4688a();
                    this.f37915b.lock();
                    while (!this.f37917d && this.f37914a.isEmpty()) {
                        this.f37916c.await();
                    }
                    this.f37915b.unlock();
                } catch (InterruptedException e) {
                    DisposableHelper.m5617a((AtomicReference<Disposable>) this);
                    m5139f();
                    throw ExceptionHelper.m4673b(e);
                }
            }
        }

        @Override // java.util.Iterator
        public T next() {
            if (hasNext()) {
                return this.f37914a.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f37914a.offer(t);
            m5139f();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f37918e = th;
            this.f37917d = true;
            m5139f();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        BlockingObservableIterator blockingObservableIterator = new BlockingObservableIterator(this.f37913b);
        this.f37912a.mo4970a(blockingObservableIterator);
        return blockingObservableIterator;
    }
}
