package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class ObservableSkipLastTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38828b;

    /* renamed from: c */
    public final TimeUnit f38829c;

    /* renamed from: d */
    public final Scheduler f38830d;

    /* renamed from: e */
    public final int f38831e;

    /* renamed from: f */
    public final boolean f38832f;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new SkipLastTimedObserver(observer, this.f38828b, this.f38829c, this.f38830d, this.f38831e, this.f38832f));
    }

    /* loaded from: classes2.dex */
    static final class SkipLastTimedObserver<T> extends AtomicInteger implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38833a;

        /* renamed from: b */
        public final long f38834b;

        /* renamed from: c */
        public final TimeUnit f38835c;

        /* renamed from: d */
        public final Scheduler f38836d;

        /* renamed from: e */
        public final SpscLinkedArrayQueue<Object> f38837e;

        /* renamed from: f */
        public final boolean f38838f;

        /* renamed from: g */
        public Disposable f38839g;

        /* renamed from: h */
        public volatile boolean f38840h;

        /* renamed from: i */
        public volatile boolean f38841i;

        /* renamed from: j */
        public Throwable f38842j;

        public SkipLastTimedObserver(Observer<? super T> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.f38833a = observer;
            this.f38834b = j;
            this.f38835c = timeUnit;
            this.f38836d = scheduler;
            this.f38837e = new SpscLinkedArrayQueue<>(i);
            this.f38838f = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38839g, disposable)) {
                this.f38839g = disposable;
                this.f38833a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m4935b() {
            if (getAndIncrement() == 0) {
                Observer<? super T> observer = this.f38833a;
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f38837e;
                boolean z = this.f38838f;
                TimeUnit timeUnit = this.f38835c;
                Scheduler scheduler = this.f38836d;
                long j = this.f38834b;
                int i = 1;
                while (!this.f38840h) {
                    boolean z2 = this.f38841i;
                    Long l = (Long) spscLinkedArrayQueue.m4787e();
                    boolean z3 = l == null;
                    long a = scheduler.mo4527a(timeUnit);
                    if (!z3 && l.longValue() > a - j) {
                        z3 = true;
                    }
                    if (z2) {
                        if (!z) {
                            Throwable th = this.f38842j;
                            if (th != null) {
                                this.f38837e.clear();
                                observer.mo117a(th);
                                return;
                            } else if (z3) {
                                observer.mo115c();
                                return;
                            }
                        } else if (z3) {
                            Throwable th2 = this.f38842j;
                            if (th2 != null) {
                                observer.mo117a(th2);
                                return;
                            } else {
                                observer.mo115c();
                                return;
                            }
                        }
                    }
                    if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        spscLinkedArrayQueue.poll();
                        observer.mo118a((Observer<? super T>) spscLinkedArrayQueue.poll());
                    }
                }
                this.f38837e.clear();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            this.f38841i = true;
            m4935b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38840h;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            this.f38837e.m4801a(Long.valueOf(this.f38836d.mo4527a(this.f38835c)), (Long) t);
            m4935b();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38842j = th;
            this.f38841i = true;
            m4935b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38840h) {
                this.f38840h = true;
                this.f38839g.mo124a();
                if (getAndIncrement() == 0) {
                    this.f38837e.clear();
                }
            }
        }
    }
}
