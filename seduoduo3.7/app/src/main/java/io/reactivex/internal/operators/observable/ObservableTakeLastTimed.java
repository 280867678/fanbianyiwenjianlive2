package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ObservableTakeLastTimed<T> extends AbstractObservableWithUpstream<T, T> {

    /* renamed from: b */
    public final long f38899b;

    /* renamed from: c */
    public final long f38900c;

    /* renamed from: d */
    public final TimeUnit f38901d;

    /* renamed from: e */
    public final Scheduler f38902e;

    /* renamed from: f */
    public final int f38903f;

    /* renamed from: g */
    public final boolean f38904g;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super T> observer) {
        this.f37911a.mo4970a(new TakeLastTimedObserver(observer, this.f38899b, this.f38900c, this.f38901d, this.f38902e, this.f38903f, this.f38904g));
    }

    /* loaded from: classes2.dex */
    static final class TakeLastTimedObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super T> f38905a;

        /* renamed from: b */
        public final long f38906b;

        /* renamed from: c */
        public final long f38907c;

        /* renamed from: d */
        public final TimeUnit f38908d;

        /* renamed from: e */
        public final Scheduler f38909e;

        /* renamed from: f */
        public final SpscLinkedArrayQueue<Object> f38910f;

        /* renamed from: g */
        public final boolean f38911g;

        /* renamed from: h */
        public Disposable f38912h;

        /* renamed from: i */
        public volatile boolean f38913i;

        /* renamed from: j */
        public Throwable f38914j;

        public TakeLastTimedObserver(Observer<? super T> observer, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.f38905a = observer;
            this.f38906b = j;
            this.f38907c = j2;
            this.f38908d = timeUnit;
            this.f38909e = scheduler;
            this.f38910f = new SpscLinkedArrayQueue<>(i);
            this.f38911g = z;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38912h, disposable)) {
                this.f38912h = disposable;
                this.f38905a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public void m4928b() {
            Throwable th;
            if (compareAndSet(false, true)) {
                Observer<? super T> observer = this.f38905a;
                SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f38910f;
                boolean z = this.f38911g;
                while (!this.f38913i) {
                    if (z || (th = this.f38914j) == null) {
                        Object poll = spscLinkedArrayQueue.poll();
                        if (poll == null) {
                            Throwable th2 = this.f38914j;
                            if (th2 != null) {
                                observer.mo117a(th2);
                                return;
                            } else {
                                observer.mo115c();
                                return;
                            }
                        } else {
                            Object poll2 = spscLinkedArrayQueue.poll();
                            if (((Long) poll).longValue() >= this.f38909e.mo4527a(this.f38908d) - this.f38907c) {
                                observer.mo118a((Observer<? super T>) poll2);
                            }
                        }
                    } else {
                        spscLinkedArrayQueue.clear();
                        observer.mo117a(th);
                        return;
                    }
                }
                spscLinkedArrayQueue.clear();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            m4928b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38913i;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            SpscLinkedArrayQueue<Object> spscLinkedArrayQueue = this.f38910f;
            long a = this.f38909e.mo4527a(this.f38908d);
            long j = this.f38907c;
            long j2 = this.f38906b;
            boolean z = j2 == Long.MAX_VALUE;
            spscLinkedArrayQueue.m4801a(Long.valueOf(a), (Long) t);
            while (!spscLinkedArrayQueue.isEmpty()) {
                if (((Long) spscLinkedArrayQueue.m4787e()).longValue() <= a - j || (!z && (spscLinkedArrayQueue.m4786f() >> 1) > j2)) {
                    spscLinkedArrayQueue.poll();
                    spscLinkedArrayQueue.poll();
                } else {
                    return;
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f38914j = th;
            m4928b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f38913i) {
                this.f38913i = true;
                this.f38912h.mo124a();
                if (compareAndSet(false, true)) {
                    this.f38910f.clear();
                }
            }
        }
    }
}
