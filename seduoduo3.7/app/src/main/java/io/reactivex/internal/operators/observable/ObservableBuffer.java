package io.reactivex.internal.operators.observable;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {

    /* renamed from: b */
    public final int f37972b;

    /* renamed from: c */
    public final int f37973c;

    /* renamed from: d */
    public final Callable<U> f37974d;

    @Override // io.reactivex.Observable
    /* renamed from: b */
    public void mo120b(Observer<? super U> observer) {
        int i = this.f37973c;
        int i2 = this.f37972b;
        if (i == i2) {
            BufferExactObserver bufferExactObserver = new BufferExactObserver(observer, i2, this.f37974d);
            if (bufferExactObserver.m5129b()) {
                this.f37911a.mo4970a(bufferExactObserver);
                return;
            }
            return;
        }
        this.f37911a.mo4970a(new BufferSkipObserver(observer, i2, i, this.f37974d));
    }

    /* loaded from: classes2.dex */
    static final class BufferExactObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super U> f37975a;

        /* renamed from: b */
        public final int f37976b;

        /* renamed from: c */
        public final Callable<U> f37977c;

        /* renamed from: d */
        public U f37978d;

        /* renamed from: e */
        public int f37979e;

        /* renamed from: f */
        public Disposable f37980f;

        public BufferExactObserver(Observer<? super U> observer, int i, Callable<U> callable) {
            this.f37975a = observer;
            this.f37976b = i;
            this.f37977c = callable;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37980f, disposable)) {
                this.f37980f = disposable;
                this.f37975a.mo119a((Disposable) this);
            }
        }

        /* renamed from: b */
        public boolean m5129b() {
            try {
                U call = this.f37977c.call();
                ObjectHelper.m5573a(call, "Empty buffer supplied");
                this.f37978d = call;
                return true;
            } catch (Throwable th) {
                Exceptions.m5628b(th);
                this.f37978d = null;
                Disposable disposable = this.f37980f;
                if (disposable == null) {
                    EmptyDisposable.m5606a(th, this.f37975a);
                    return false;
                }
                disposable.mo124a();
                this.f37975a.mo117a(th);
                return false;
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            U u = this.f37978d;
            if (u != null) {
                this.f37978d = null;
                if (!u.isEmpty()) {
                    this.f37975a.mo118a((Observer<? super U>) u);
                }
                this.f37975a.mo115c();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37980f.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37980f.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            U u = this.f37978d;
            if (u != null) {
                u.add(t);
                int i = this.f37979e + 1;
                this.f37979e = i;
                if (i >= this.f37976b) {
                    this.f37975a.mo118a((Observer<? super U>) u);
                    this.f37979e = 0;
                    m5129b();
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f37978d = null;
            this.f37975a.mo117a(th);
        }
    }

    /* loaded from: classes2.dex */
    static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements Observer<T>, Disposable {

        /* renamed from: a */
        public final Observer<? super U> f37981a;

        /* renamed from: b */
        public final int f37982b;

        /* renamed from: c */
        public final int f37983c;

        /* renamed from: d */
        public final Callable<U> f37984d;

        /* renamed from: e */
        public Disposable f37985e;

        /* renamed from: f */
        public final ArrayDeque<U> f37986f = new ArrayDeque<>();

        /* renamed from: g */
        public long f37987g;

        public BufferSkipObserver(Observer<? super U> observer, int i, int i2, Callable<U> callable) {
            this.f37981a = observer;
            this.f37982b = i;
            this.f37983c = i2;
            this.f37984d = callable;
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo119a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37985e, disposable)) {
                this.f37985e = disposable;
                this.f37981a.mo119a((Disposable) this);
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: c */
        public void mo115c() {
            while (!this.f37986f.isEmpty()) {
                this.f37981a.mo118a((Observer<? super U>) this.f37986f.poll());
            }
            this.f37981a.mo115c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37985e.mo123d();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37985e.mo124a();
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo118a(T t) {
            long j = this.f37987g;
            this.f37987g = 1 + j;
            if (j % this.f37983c == 0) {
                try {
                    U call = this.f37984d.call();
                    ObjectHelper.m5573a(call, "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
                    this.f37986f.offer(call);
                } catch (Throwable th) {
                    this.f37986f.clear();
                    this.f37985e.mo124a();
                    this.f37981a.mo117a(th);
                    return;
                }
            }
            Iterator<U> it = this.f37986f.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t);
                if (this.f37982b <= next.size()) {
                    it.remove();
                    this.f37981a.mo118a((Observer<? super U>) next);
                }
            }
        }

        @Override // io.reactivex.Observer
        /* renamed from: a */
        public void mo117a(Throwable th) {
            this.f37986f.clear();
            this.f37981a.mo117a(th);
        }
    }
}
