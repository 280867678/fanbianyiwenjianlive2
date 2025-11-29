package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* loaded from: classes2.dex */
public final class BlockingFlowableNext<T> implements Iterable<T> {

    /* renamed from: a */
    public final Publisher<? extends T> f35874a;

    /* loaded from: classes2.dex */
    static final class NextIterator<T> implements Iterator<T> {

        /* renamed from: a */
        public final NextSubscriber<T> f35875a;

        /* renamed from: b */
        public final Publisher<? extends T> f35876b;

        /* renamed from: c */
        public T f35877c;

        /* renamed from: d */
        public boolean f35878d = true;

        /* renamed from: e */
        public boolean f35879e = true;

        /* renamed from: f */
        public Throwable f35880f;

        /* renamed from: g */
        public boolean f35881g;

        public NextIterator(Publisher<? extends T> publisher, NextSubscriber<T> nextSubscriber) {
            this.f35876b = publisher;
            this.f35875a = nextSubscriber;
        }

        /* renamed from: a */
        public final boolean m5529a() {
            try {
                if (!this.f35881g) {
                    this.f35881g = true;
                    this.f35875a.m5527h();
                    Flowable.m5738a(this.f35876b).m5732f().m5745a((FlowableSubscriber<? super Notification<T>>) this.f35875a);
                }
                Notification<T> i = this.f35875a.m5526i();
                if (i.m5715f()) {
                    this.f35879e = false;
                    this.f35877c = i.m5718c();
                    return true;
                }
                this.f35878d = false;
                if (i.m5717d()) {
                    return false;
                }
                if (i.m5716e()) {
                    this.f35880f = i.m5719b();
                    throw ExceptionHelper.m4673b(this.f35880f);
                }
                throw new IllegalStateException("Should not reach here");
            } catch (InterruptedException e) {
                this.f35875a.mo124a();
                this.f35880f = e;
                throw ExceptionHelper.m4673b(e);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Throwable th = this.f35880f;
            if (th != null) {
                throw ExceptionHelper.m4673b(th);
            } else if (!this.f35878d) {
                return false;
            } else {
                return !this.f35879e || m5529a();
            }
        }

        @Override // java.util.Iterator
        public T next() {
            Throwable th = this.f35880f;
            if (th != null) {
                throw ExceptionHelper.m4673b(th);
            } else if (hasNext()) {
                this.f35879e = true;
                return this.f35877c;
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
    public static final class NextSubscriber<T> extends DisposableSubscriber<Notification<T>> {

        /* renamed from: b */
        public final BlockingQueue<Notification<T>> f35882b = new ArrayBlockingQueue(1);

        /* renamed from: c */
        public final AtomicInteger f35883c = new AtomicInteger();

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo291a(Object obj) {
            m5528a((Notification) ((Notification) obj));
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: c */
        public void mo288c() {
        }

        /* renamed from: h */
        public void m5527h() {
            this.f35883c.set(1);
        }

        /* renamed from: i */
        public Notification<T> m5526i() throws InterruptedException {
            m5527h();
            BlockingHelper.m4688a();
            return this.f35882b.take();
        }

        @Override // org.reactivestreams.Subscriber
        /* renamed from: a */
        public void mo290a(Throwable th) {
            RxJavaPlugins.m4582b(th);
        }

        /* renamed from: a */
        public void m5528a(Notification<T> notification) {
            if (this.f35883c.getAndSet(0) == 1 || !notification.m5715f()) {
                while (!this.f35882b.offer(notification)) {
                    Notification<T> poll = this.f35882b.poll();
                    if (poll != null && !poll.m5715f()) {
                        notification = poll;
                    }
                }
            }
        }
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return new NextIterator(this.f35874a, new NextSubscriber());
    }
}
