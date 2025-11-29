package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.ObservableQueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.observers.SerializedObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class ObservableBufferTimed<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final long f38023b;

    /* renamed from: c */
    public final long f38024c;

    /* renamed from: d */
    public final TimeUnit f38025d;

    /* renamed from: e */
    public final Scheduler f38026e;

    /* renamed from: f */
    public final Callable<U> f38027f;

    /* renamed from: g */
    public final int f38028g;

    /* renamed from: h */
    public final boolean f38029h;

    /* loaded from: classes2.dex */
    static final class BufferExactBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {

        /* renamed from: g */
        public final Callable<U> f38030g;

        /* renamed from: h */
        public final long f38031h;

        /* renamed from: i */
        public final TimeUnit f38032i;

        /* renamed from: j */
        public final int f38033j;

        /* renamed from: k */
        public final boolean f38034k;

        /* renamed from: l */
        public final Scheduler.Worker f38035l;

        /* renamed from: m */
        public U f38036m;

        /* renamed from: n */
        public Disposable f38037n;

        /* renamed from: o */
        public Disposable f38038o;

        /* renamed from: p */
        public long f38039p;

        /* renamed from: q */
        public long f38040q;

        public BufferExactBoundedObserver(Observer<? super U> observer, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, Scheduler.Worker worker) {
            super(observer, new MpscLinkedQueue());
            this.f38030g = callable;
            this.f38031h = j;
            this.f38032i = timeUnit;
            this.f38033j = i;
            this.f38034k = z;
            this.f38035l = worker;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo4649a(Observer observer, Object obj) {
            m5118a((Observer<? super Observer>) observer, (Observer) ((Collection) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            U u;
            this.f38035l.mo124a();
            synchronized (this) {
                u = this.f38036m;
                this.f38036m = null;
            }
            this.f35665c.offer(u);
            this.f35667e = true;
            if (m5555e()) {
                QueueDrainHelper.m4631a((SimplePlainQueue) this.f35665c, (Observer) this.f35664b, false, (Disposable) this, (ObservableQueueDrain) this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35666d;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                U call = this.f38030g.call();
                ObjectHelper.m5573a(call, "The bufferSupplier returned a null buffer");
                U u = call;
                synchronized (this) {
                    U u2 = this.f38036m;
                    if (u2 != null && this.f38039p == this.f38040q) {
                        this.f38036m = u;
                        m5556b(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                mo124a();
                this.f35664b.mo117a(th);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38038o, disposable)) {
                this.f38038o = disposable;
                try {
                    U call = this.f38030g.call();
                    ObjectHelper.m5573a(call, "The buffer supplied is null");
                    this.f38036m = call;
                    this.f35664b.mo119a((Disposable) this);
                    Scheduler.Worker worker = this.f38035l;
                    long j = this.f38031h;
                    this.f38037n = worker.mo4779a(this, j, j, this.f38032i);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    disposable.mo124a();
                    EmptyDisposable.m5606a(th, this.f35664b);
                    this.f38035l.mo124a();
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            synchronized (this) {
                U u = this.f38036m;
                if (u != null) {
                    u.add(t);
                    if (u.size() >= this.f38033j) {
                        this.f38036m = null;
                        this.f38039p++;
                        if (this.f38034k) {
                            this.f38037n.mo124a();
                        }
                        m5556b(u, false, this);
                        try {
                            U call = this.f38030g.call();
                            ObjectHelper.m5573a(call, "The buffer supplied is null");
                            U u2 = call;
                            synchronized (this) {
                                this.f38036m = u2;
                                this.f38040q++;
                            }
                            if (this.f38034k) {
                                Scheduler.Worker worker = this.f38035l;
                                long j = this.f38031h;
                                this.f38037n = worker.mo4779a(this, j, j, this.f38032i);
                            }
                        } catch (Throwable th) {
                            Exceptions.m5628b(th);
                            this.f35664b.mo117a(th);
                            mo124a();
                        }
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            synchronized (this) {
                this.f38036m = null;
            }
            this.f35664b.mo117a(th);
            this.f38035l.mo124a();
        }

        /* renamed from: a */
        public void m5118a(Observer<? super U> observer, U u) {
            observer.mo118a((Observer<? super U>) u);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f35666d) {
                this.f35666d = true;
                this.f38038o.mo124a();
                this.f38035l.mo124a();
                synchronized (this) {
                    this.f38036m = null;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferExactUnboundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {

        /* renamed from: g */
        public final Callable<U> f38041g;

        /* renamed from: h */
        public final long f38042h;

        /* renamed from: i */
        public final TimeUnit f38043i;

        /* renamed from: j */
        public final Scheduler f38044j;

        /* renamed from: k */
        public Disposable f38045k;

        /* renamed from: l */
        public U f38046l;

        /* renamed from: m */
        public final AtomicReference<Disposable> f38047m = new AtomicReference<>();

        public BufferExactUnboundedObserver(Observer<? super U> observer, Callable<U> callable, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(observer, new MpscLinkedQueue());
            this.f38041g = callable;
            this.f38042h = j;
            this.f38043i = timeUnit;
            this.f38044j = scheduler;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo4649a(Observer observer, Object obj) {
            m5117a((Observer<? super Observer>) observer, (Observer) ((Collection) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            U u;
            synchronized (this) {
                u = this.f38046l;
                this.f38046l = null;
            }
            if (u != null) {
                this.f35665c.offer(u);
                this.f35667e = true;
                if (m5555e()) {
                    QueueDrainHelper.m4631a((SimplePlainQueue) this.f35665c, (Observer) this.f35664b, false, (Disposable) null, (ObservableQueueDrain) this);
                }
            }
            DisposableHelper.m5617a(this.f38047m);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f38047m.get() == DisposableHelper.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            U u;
            try {
                U call = this.f38041g.call();
                ObjectHelper.m5573a(call, "The bufferSupplier returned a null buffer");
                U u2 = call;
                synchronized (this) {
                    u = this.f38046l;
                    if (u != null) {
                        this.f38046l = u2;
                    }
                }
                if (u == null) {
                    DisposableHelper.m5617a(this.f38047m);
                } else {
                    m5557a(u, false, this);
                }
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f35664b.mo117a(th);
                mo124a();
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38045k, disposable)) {
                this.f38045k = disposable;
                try {
                    U call = this.f38041g.call();
                    ObjectHelper.m5573a(call, "The buffer supplied is null");
                    this.f38046l = call;
                    this.f35664b.mo119a((Disposable) this);
                    if (!this.f35666d) {
                        Scheduler scheduler = this.f38044j;
                        long j = this.f38042h;
                        Disposable a = scheduler.mo4753a(this, j, j, this.f38043i);
                        if (!this.f38047m.compareAndSet(null, a)) {
                            a.mo124a();
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    mo124a();
                    EmptyDisposable.m5606a(th, this.f35664b);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            synchronized (this) {
                U u = this.f38046l;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            synchronized (this) {
                this.f38046l = null;
            }
            this.f35664b.mo117a(th);
            DisposableHelper.m5617a(this.f38047m);
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a(this.f38047m);
            this.f38045k.mo124a();
        }

        /* renamed from: a */
        public void m5117a(Observer<? super U> observer, U u) {
            this.f35664b.mo118a((Observer<? super V>) u);
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferSkipBoundedObserver<T, U extends Collection<? super T>> extends QueueDrainObserver<T, U, U> implements Runnable, Disposable {

        /* renamed from: g */
        public final Callable<U> f38048g;

        /* renamed from: h */
        public final long f38049h;

        /* renamed from: i */
        public final long f38050i;

        /* renamed from: j */
        public final TimeUnit f38051j;

        /* renamed from: k */
        public final Scheduler.Worker f38052k;

        /* renamed from: l */
        public final List<U> f38053l = new LinkedList();

        /* renamed from: m */
        public Disposable f38054m;

        /* loaded from: classes2.dex */
        final class RemoveFromBuffer implements Runnable {

            /* renamed from: a */
            public final U f38055a;

            public RemoveFromBuffer(U u) {
                this.f38055a = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.f38053l.remove(this.f38055a);
                }
                BufferSkipBoundedObserver bufferSkipBoundedObserver = BufferSkipBoundedObserver.this;
                bufferSkipBoundedObserver.m5556b(this.f38055a, false, bufferSkipBoundedObserver.f38052k);
            }
        }

        /* loaded from: classes2.dex */
        final class RemoveFromBufferEmit implements Runnable {

            /* renamed from: a */
            public final U f38056a;

            public RemoveFromBufferEmit(U u) {
                this.f38056a = u;
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (BufferSkipBoundedObserver.this) {
                    BufferSkipBoundedObserver.this.f38053l.remove(this.f38056a);
                }
                BufferSkipBoundedObserver bufferSkipBoundedObserver = BufferSkipBoundedObserver.this;
                bufferSkipBoundedObserver.m5556b(this.f38056a, false, bufferSkipBoundedObserver.f38052k);
            }
        }

        public BufferSkipBoundedObserver(Observer<? super U> observer, Callable<U> callable, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker) {
            super(observer, new MpscLinkedQueue());
            this.f38048g = callable;
            this.f38049h = j;
            this.f38050i = j2;
            this.f38051j = timeUnit;
            this.f38052k = worker;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.internal.observers.QueueDrainObserver, io.reactivex.internal.util.ObservableQueueDrain
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo4649a(Observer observer, Object obj) {
            m5116a((Observer<? super Observer>) observer, (Observer) ((Collection) obj));
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            ArrayList<Collection> arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.f38053l);
                this.f38053l.clear();
            }
            for (Collection collection : arrayList) {
                this.f35665c.offer(collection);
            }
            this.f35667e = true;
            if (m5555e()) {
                QueueDrainHelper.m4631a((SimplePlainQueue) this.f35665c, (Observer) this.f35664b, false, (Disposable) this.f38052k, (ObservableQueueDrain) this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f35666d;
        }

        /* renamed from: g */
        public void m5113g() {
            synchronized (this) {
                this.f38053l.clear();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f35666d) {
                try {
                    U call = this.f38048g.call();
                    ObjectHelper.m5573a(call, "The bufferSupplier returned a null buffer");
                    U u = call;
                    synchronized (this) {
                        if (!this.f35666d) {
                            this.f38053l.add(u);
                            this.f38052k.mo4524a(new RemoveFromBuffer(u), this.f38049h, this.f38051j);
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    this.f35664b.mo117a(th);
                    mo124a();
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f38054m, disposable)) {
                this.f38054m = disposable;
                try {
                    U call = this.f38048g.call();
                    ObjectHelper.m5573a(call, "The buffer supplied is null");
                    U u = call;
                    this.f38053l.add(u);
                    this.f35664b.mo119a((Disposable) this);
                    Scheduler.Worker worker = this.f38052k;
                    long j = this.f38050i;
                    worker.mo4779a(this, j, j, this.f38051j);
                    this.f38052k.mo4524a(new RemoveFromBufferEmit(u), this.f38049h, this.f38051j);
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    disposable.mo124a();
                    EmptyDisposable.m5606a(th, this.f35664b);
                    this.f38052k.mo124a();
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            synchronized (this) {
                for (U u : this.f38053l) {
                    u.add(t);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f35667e = true;
            m5113g();
            this.f35664b.mo117a(th);
            this.f38052k.mo124a();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            if (!this.f35666d) {
                this.f35666d = true;
                m5113g();
                this.f38054m.mo124a();
                this.f38052k.mo124a();
            }
        }

        /* renamed from: a */
        public void m5116a(Observer<? super U> observer, U u) {
            observer.mo118a((Observer<? super U>) u);
        }
    }

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        if (this.f38023b == this.f38024c && this.f38028g == Integer.MAX_VALUE) {
            this.f37911a.mo4970a(new BufferExactUnboundedObserver(new SerializedObserver(observer), this.f38027f, this.f38023b, this.f38025d, this.f38026e));
            return;
        }
        Scheduler.Worker b = this.f38026e.mo4526b();
        if (this.f38023b == this.f38024c) {
            this.f37911a.mo4970a(new BufferExactBoundedObserver(new SerializedObserver(observer), this.f38027f, this.f38023b, this.f38025d, this.f38028g, this.f38029h, b));
        } else {
            this.f37911a.mo4970a(new BufferSkipBoundedObserver(new SerializedObserver(observer), this.f38027f, this.f38023b, this.f38024c, this.f38025d, b));
        }
    }
}
